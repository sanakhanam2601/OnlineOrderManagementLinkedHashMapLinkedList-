import java.sql.*;
import java.util.LinkedHashMap;

public class OrderDAO {
    public LinkedHashMap<Integer, Order> getAllOrders() {
        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        String sql = "SELECT order_id, customer_name, product_name, total_amount, order_status FROM orders ORDER BY order_id";
        try (Connection con = DBConnection.getConnection(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Order order = new Order(rs.getInt("order_id"), rs.getString("customer_name"), rs.getString("product_name"),
                        rs.getDouble("total_amount"), rs.getString("order_status"));
                orders.put(order.getOrderId(), order);
            }
        } catch (SQLException e) { System.out.println("Database error: " + e.getMessage()); }
        return orders;
    }

    public boolean updateStatus(int orderId, String status) {
        String sql = "UPDATE orders SET order_status=? WHERE order_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.out.println("Database error: " + e.getMessage()); return false; }
    }

    public boolean insertOrder(Order order) {
        String sql = "INSERT INTO orders(order_id, customer_name, product_name, total_amount, order_status) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, order.getOrderId()); ps.setString(2, order.getCustomerName()); ps.setString(3, order.getProductName());
            ps.setDouble(4, order.getTotalAmount()); ps.setString(5, order.getOrderStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.out.println("Database error: " + e.getMessage()); return false; }
    }
}
