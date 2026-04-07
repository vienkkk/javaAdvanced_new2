package dao;

import utils.DBConnection;

import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderDAO {
    public int createOrder(int userId) throws Exception{
        Connection conn = DBConnection.getConnection();
        String sql = "insert into Orders(user_id) values (?)";

        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ps.setInt(1,userId);
        ps.executeUpdate();

        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

}
