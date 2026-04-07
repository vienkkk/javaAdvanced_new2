package dao;

import entity.Product;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO {
    public Product getById(int id) throws Exception{
        Connection conn = DBConnection.getConnection();
        String sql = "select * from Products where id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1,id);

        ResultSet rs = ps.executeQuery();
        if(rs.next()){
            return new Product(rs.getInt("id"),rs.getString("name"),
                    rs.getDouble("price"),rs.getInt("stock"));
        }
        return null;
    }
    public void updateStock(int productId,int quantity) throws Exception{
        Connection conn = DBConnection.getConnection();
        String sql = "update Products set stock = stock-? where id=?";
        PreparedStatement ps= conn.prepareStatement(sql);
        ps.setInt(1,quantity);
        ps.setInt(2,productId);
        ps.executeUpdate();
    }
}
