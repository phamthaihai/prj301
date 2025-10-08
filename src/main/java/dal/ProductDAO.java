package dal;

import model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO extends DBContext {

    public List<Product> getAllProductsWithVariants() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT p.pro_id, p.pro_name, p.pro_description, p.category_id, p.imageUrl, " +
                     "pv.pro_variance_id, pv.price, c.color_name, s.size_name " +
                     "FROM Product AS p " +
                     "JOIN Pro_variance AS pv ON p.pro_id = pv.pro_id " +
                     "JOIN Color AS c ON pv.color_id = c.color_id " +
                     "JOIN Size AS s ON pv.size_id = s.size_id";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Product product = new Product();
                product.setProId(rs.getInt("pro_id"));
                product.setProName(rs.getString("pro_name"));
                product.setProDescription(rs.getString("pro_description"));
                product.setCategoryId(rs.getInt("category_id"));
                product.setImageUrl(rs.getString("imageUrl"));
                product.setProVarianceId(rs.getInt("pro_variance_id"));
                product.setPrice(rs.getDouble("price"));
                product.setColorName(rs.getString("color_name"));
                product.setSizeName(rs.getString("size_name"));
                
                list.add(product);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addProduct(Product product) throws SQLException {
    // SQL Server
    String sqlProduct = "INSERT INTO Product (pro_name, pro_description, category_id, imageUrl) VALUES (?, ?, ?, ?)";
    String sqlVariant = "INSERT INTO Pro_variance (pro_id, price, color_id, size_id) VALUES (?, ?, ?, ?)";
    
    // Thêm các câu lệnh SQL để kiểm tra và thêm Color/Size nếu cần
    String sqlCheckColor = "SELECT color_id FROM Color WHERE color_name = ?";
    String sqlAddColor = "INSERT INTO Color (color_name) VALUES (?)";
    String sqlCheckSize = "SELECT size_id FROM Size WHERE size_name = ?";
    String sqlAddSize = "INSERT INTO Size (size_name) VALUES (?)";

    try (Connection conn = getConnection();
         PreparedStatement psProduct = conn.prepareStatement(sqlProduct, Statement.RETURN_GENERATED_KEYS);
         PreparedStatement psVariant = conn.prepareStatement(sqlVariant);
         PreparedStatement psCheckColor = conn.prepareStatement(sqlCheckColor);
         PreparedStatement psAddColor = conn.prepareStatement(sqlAddColor, Statement.RETURN_GENERATED_KEYS);
         PreparedStatement psCheckSize = conn.prepareStatement(sqlCheckSize);
         PreparedStatement psAddSize = conn.prepareStatement(sqlAddSize, Statement.RETURN_GENERATED_KEYS)) {
        
        conn.setAutoCommit(false); // Bắt đầu transaction
        
        // 1. Thêm hoặc lấy color_id
        int colorId = -1;
        psCheckColor.setString(1, product.getColorName());
        try (ResultSet rs = psCheckColor.executeQuery()) {
            if (rs.next()) {
                colorId = rs.getInt(1);
            } else {
                psAddColor.setString(1, product.getColorName());
                psAddColor.executeUpdate();
                try (ResultSet generatedKeys = psAddColor.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        colorId = generatedKeys.getInt(1);
                    }
                }
            }
        }
        
        // 2. Thêm hoặc lấy size_id
        int sizeId = -1;
        psCheckSize.setString(1, product.getSizeName());
        try (ResultSet rs = psCheckSize.executeQuery()) {
            if (rs.next()) {
                sizeId = rs.getInt(1);
            } else {
                psAddSize.setString(1, product.getSizeName());
                psAddSize.executeUpdate();
                try (ResultSet generatedKeys = psAddSize.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        sizeId = generatedKeys.getInt(1);
                    }
                }
            }
        }

        // 3. Thêm sản phẩm vào bảng Product
        psProduct.setString(1, product.getProName());
        psProduct.setString(2, product.getProDescription());
        psProduct.setInt(3, product.getCategoryId());
        psProduct.setString(4, product.getImageUrl());
        psProduct.executeUpdate();
        
        int proId;
        try (ResultSet generatedKeys = psProduct.getGeneratedKeys()) {
            if (generatedKeys.next()) {
                proId = generatedKeys.getInt(1);
            } else {
                throw new SQLException("Failed to get product ID, no keys generated.");
            }
        }
        
        // 4. Thêm biến thể sản phẩm vào bảng Pro_variance
        psVariant.setInt(1, proId);
        psVariant.setDouble(2, product.getPrice());
        psVariant.setInt(3, colorId);
        psVariant.setInt(4, sizeId);
        psVariant.executeUpdate();

        conn.commit(); // Hoàn thành transaction
    } catch (SQLException e) {
        // Nếu có lỗi, rollback transaction để không có dữ liệu rác
        // conn.rollback(); // Cần thêm dòng này nếu bạn muốn rollback
        throw e;
    }
}

    public void updateProductVariant(Product product) throws SQLException {
        String sql = "UPDATE Pro_variance SET price=?, color_id=(SELECT color_id FROM Color WHERE color_name = ?), size_id=(SELECT size_id FROM Size WHERE size_name = ?) WHERE pro_variance_id=?";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setDouble(1, product.getPrice());
            ps.setString(2, product.getColorName());
            ps.setString(3, product.getSizeName());
            ps.setInt(4, product.getProVarianceId());
            ps.executeUpdate();
        }
    }
    
    public void deleteProductVariant(int proVarianceId) throws SQLException {
        String sql = "DELETE FROM Pro_variance WHERE pro_variance_id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, proVarianceId);
            ps.executeUpdate();
        }
    }
    
    public Product getProductVariantById(int proVarianceId) throws SQLException {
        Product product = null;
        String sql = "SELECT p.pro_id, p.pro_name, p.pro_description, p.category_id, p.imageUrl, pv.pro_variance_id, pv.price, c.color_name, s.size_name " +
                     "FROM Product AS p " +
                     "JOIN Pro_variance AS pv ON p.pro_id = pv.pro_id " +
                     "JOIN Color AS c ON pv.color_id = c.color_id " +
                     "JOIN Size AS s ON pv.size_id = s.size_id " +
                     "WHERE pv.pro_variance_id = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, proVarianceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    product = new Product();
                    product.setProId(rs.getInt("pro_id"));
                    product.setProName(rs.getString("pro_name"));
                    product.setProDescription(rs.getString("pro_description"));
                    product.setCategoryId(rs.getInt("category_id"));
                    product.setImageUrl(rs.getString("imageUrl"));
                    product.setProVarianceId(rs.getInt("pro_variance_id"));
                    product.setPrice(rs.getDouble("price"));
                    product.setColorName(rs.getString("color_name"));
                    product.setSizeName(rs.getString("size_name"));
                }
            }
        }
        return product;
    }
}