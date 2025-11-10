package db;

import model.Order;
import java.sql.*;

public class DBHandler {
    private static final String URL = "jdbc:mysql://localhost:3306/orderdb";
    private static final String USER = "root";
    private static final String PASS = "password";

    public static void saveOrder(Order order) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "INSERT INTO orders (order_id, customer_name, item, timestamp) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, order.getOrderId());
            stmt.setString(2, order.getCustomerName());
            stmt.setString(3, order.getItem());
            stmt.setTimestamp(4, Timestamp.valueOf(order.getTimestamp()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
