package util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String DRIVER  = "com.mysql.cj.jdbc.Driver";
    private static final String URL    = "jdbc:mysql://localhost:3306/qlsv_lamthem";
    private static final String USER = "root";
    private static final String PASS = "nhokuccu123";

    // mở kết nối và trả ra đối tượng Connection để làm việc
    public static Connection openConnection() {
        Connection conn = null;
        try {
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    // Phương thức đóng kết nối Connection

    public static void closeConnection(Connection conn, CallableStatement callStmt) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e)  {
                throw  new RuntimeException(e);
            }
        }
        if(callStmt != null) {
            try {
                callStmt.close();
            } catch (SQLException e)  {
                throw  new RuntimeException(e);
            }
        }
    }
}
