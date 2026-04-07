package dao;

import entity.OrderDetail;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

public class OrderDetailDAO {
    public void insertBatch(int orderId, List<OrderDetail> details) throws Exception{
        Connection conn = DBConnection.getConnection();
        String sql = "insert into Order_Deails(order_id,product_id,quantity) values(?,?,?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        for(OrderDetail d : details){
            ps.setInt(1,orderId);
            ps.setInt(2,d.getProductId());
            ps.setInt(3,d.getQuantity());
            ps.addBatch();
        }
        ps.executeBatch();
    }
}
