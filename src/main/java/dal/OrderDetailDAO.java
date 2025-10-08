package dal;

import model.OrderDetail;
import java.sql.*;
import java.util.*;

public class OrderDetailDAO {

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    public List<OrderDetail> getOrderDetails(int orderId) {
        List<OrderDetail> list = new ArrayList<>();

        String sql = """
            SELECT p.pro_name, c.color_name, s.size_name, od.quantity, od.unit_price
            FROM Order_Detail od
            JOIN Pro_variance pv ON od.pro_variance_id = pv.pro_variance_id
            JOIN Product p ON pv.pro_id = p.pro_id
            JOIN Color c ON pv.color_id = c.color_id
            JOIN Size s ON pv.size_id = s.size_id
            WHERE od.order_id = ?
        """;

        try {
            conn = new DBContext().getConnection();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, orderId);
            rs = ps.executeQuery();

            while (rs.next())  {
                OrderDetail detail = new OrderDetail(
                        rs.getString("pro_name"),
                        rs.getString("color_name"),
                        rs.getString("size_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("unit_price"),
                        rs.getDouble("unit_price") * rs.getInt("quantity") // tổng tiền
                );
                list.add(detail);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Đóng kết nối
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return list;
    }
}
