package service;

import dao.*;
import entity.OrderDetail;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class OrderService {

    public void placeOrder(int userId, List<OrderDetail> details) {
        try {
            Connection conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // check stock + lock
            for (OrderDetail d : details) {
                String sql = "SELECT stock FROM Products WHERE id = ? FOR UPDATE";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, d.getProductId());

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    int stock = rs.getInt("stock");
                    if (stock < d.getQuantity()) {
                        throw new Exception("Out of stock");
                    }
                }
            }

            OrderDAO orderDAO = new OrderDAO();
            int orderId = orderDAO.createOrder(userId);

            ProductDAO productDAO = new ProductDAO();
            for (OrderDetail d : details) {
                productDAO.updateStock(d.getProductId(), d.getQuantity());
            }

            OrderDetailDAO detailDAO = new OrderDetailDAO();
            detailDAO.insertBatch(orderId, details);

            conn.commit();

        } catch (Exception e) {
            try {
                DBConnection.getConnection().rollback();
            } catch (Exception ex) {}
            System.out.println("FAILED: " + e.getMessage());
        }
    }
}
