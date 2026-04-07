package service;

import utils.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

public class ReportService {

    public void getTopBuyers() throws Exception {
        Connection conn = DBConnection.getConnection();

        CallableStatement cs = conn.prepareCall("{CALL SP_GetTopBuyers()}");
        ResultSet rs = cs.executeQuery();

        while (rs.next()) {
            System.out.println(
                    "User: " + rs.getInt("user_id") +
                            " Orders: " + rs.getInt("total_orders")
            );
        }
    }
}