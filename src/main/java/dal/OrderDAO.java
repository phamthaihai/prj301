/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.Order;
import model.OrderDetail;

/**
 *
 * @author Admin
 */
public class OrderDAO {
    private Connection conn;

    public OrderDAO(Connection conn) {
        this.conn = conn;
    }
    public OrderDAO() {
    try {
        this.conn = DBContext.getConnection();  // hoặc MyDB.getConnection() tùy tên class
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    // Lấy danh sách đơn hàng
    public List<Order> getAllOrders() throws SQLException {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.order_id, o.user_id, a.Fullname, o.order_date, o.total_amount, o.status " +
                     "FROM Orders o JOIN Accounts a ON o.user_id = a.account_id";

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Order o = new Order();
            o.setOrderId(rs.getInt("order_id"));
            o.setUserId(rs.getInt("user_id"));
            o.setCustomerName(rs.getString("Fullname"));
            o.setOrderDate(rs.getDate("order_date"));
            o.setTotalAmount(rs.getDouble("total_amount"));
            o.setStatus(rs.getString("status"));
            list.add(o);
        }
        return list;
    }
    
    

//        while (rs.next()) {
//            OrderDetail od = new OrderDetail();
//            od.setOrderId(rs.getInt("order_id"));
//            od.setVarianceId(rs.getInt("variance_id"));
//            od.setQuantity(rs.getInt("quantity"));
//            od.setPrice(rs.getDouble("price"));
//
//            // Thêm thông tin sản phẩm
//            od.setProductName(rs.getString("product_name"));
//            od.setColor(rs.getString("color"));
//            od.setSize(rs.getString("size"));
//
//            list.add(od);
//        }

//        while (rs.next()) {
//            OrderDetail od = new OrderDetail();
//            od.setOrderId(rs.getInt("order_id"));
//            od.setVarianceId(rs.getInt("variance_id"));
//            od.setQuantity(rs.getInt("quantity"));
//            od.setPrice(rs.getDouble("price"));
//
//            // Thêm thông tin sản phẩm
//            od.setProductName(rs.getString("product_name"));
//            od.setColor(rs.getString("color"));
//            od.setSize(rs.getString("size"));
//
//            list.add(od);
//        }

public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
    List<OrderDetail> list = new ArrayList<>();
    String sql = 
    "SELECT od.order_id, od.variance_id, od.quantity, pv.price, " +
    "p.pro_name AS product_name, c.color_name AS color, s.size_name AS size " +
    "FROM Order_Detail od " +
    "JOIN Pro_variance pv ON od.variance_id = pv.variance_id " +
    "JOIN Product p ON pv.pro_id = p.pro_id " +
    "JOIN Color c ON pv.color_id = c.color_id " +
    "JOIN Size s ON pv.size_id = s.size_id " +
    "WHERE od.order_id = ?";


    try (Connection conn = new DBContext().getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, orderId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            OrderDetail od = new OrderDetail(rs.getString("pro_name"), rs.getString("color_name"), rs.getString("size_name"), rs.getInt("quantity"), rs.getDouble("unit_price"), rs.getDouble("unit_price") * rs.getInt("quantity"));
            od.setOrderId(rs.getInt("order_id"));
            od.setVarianceId(rs.getInt("variance_id"));
            od.setQuantity(rs.getInt("quantity"));
            od.setPrice(rs.getDouble("price"));
            od.setProductName(rs.getString("product_name"));
            od.setColor(rs.getString("color"));
            od.setSize(rs.getString("size"));
            list.add(od);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}



    
    // Thêm đơn hàng
    public void addOrder(int userId, double totalAmount, String status) {
    String sql = "INSERT INTO Orders (user_id, order_date, status, total_amount) VALUES (?, ?, ?, ?)";
    try (Connection conn = new DBContext().getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setInt(1, userId);
        stmt.setDate(2, java.sql.Date.valueOf(LocalDate.now())); // ngày hiện tại
        stmt.setString(3, status);
        stmt.setDouble(4, totalAmount);

        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    // Cập nhật đơn hàng
    public void updateOrder(int orderId, double total, String status) throws SQLException {
        String sql = "UPDATE Orders SET total_amount = ?, status = ? WHERE order_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, total);
            ps.setString(2, status);
            ps.setInt(3, orderId);
            ps.executeUpdate();
        }
    }

    // Xóa đơn hàng
    public void deleteOrder(int orderId) throws SQLException {
        String sql1 = "DELETE FROM Order_Detail WHERE order_id = ?";
        String sql2 = "DELETE FROM Orders WHERE order_id = ?";
        try (
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            PreparedStatement ps2 = conn.prepareStatement(sql2)
        ) {
            ps1.setInt(1, orderId);
            ps1.executeUpdate();

            ps2.setInt(1, orderId);
            ps2.executeUpdate();
        }
    }
}

