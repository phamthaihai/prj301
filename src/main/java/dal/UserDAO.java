package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Users;

public class UserDAO extends DBContext {

    // Get all users
    public List<Users> getAllUsers() {
        List<Users> listUsers = new ArrayList<>();
        String sql = "SELECT * FROM Users";
        try (PreparedStatement stm = c.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                listUsers.add(new Users(
                    rs.getInt("users_id"),
                    rs.getString("users_name"),
                    rs.getString("users_mail"),
                    rs.getString("users_phone"),
                    rs.getString("users_address"),
                    rs.getString("users_password"),
                    rs.getInt("role")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listUsers;
    }

    // Add a new user
    public boolean addUser(Users user) {
        String sql = "INSERT INTO Users (users_name, users_mail, users_phone, users_address, users_password, role) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, user.getUsers_name());
            stm.setString(2, user.getUsers_mail());
            stm.setString(3, user.getUsers_phone());
            stm.setString(4, user.getUsers_address());
            stm.setString(5, user.getUsers_password());
            stm.setInt(6, user.getRole());
            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Delete a user
    public boolean deleteUser(int users_id) {
        
        String sqlDeleteFeedback = "DELETE FROM Feedback WHERE user_id = ?";
        String sqlDeleteOrders = "DELETE FROM Orders WHERE user_id = ?";
        String sqlDeleteOrdersNew = "DELETE FROM Orders_New WHERE user_id = ?";
        String sqlDeleteAccounts = "DELETE FROM Accounts WHERE users_id = ?";
        String sqlDeleteUser = "DELETE FROM Users WHERE users_id = ?";

        try {
            
            try (PreparedStatement stmFeedback = c.prepareStatement(sqlDeleteFeedback)) {
                stmFeedback.setInt(1, users_id);
                stmFeedback.executeUpdate();
            }

            try (PreparedStatement stmOrders = c.prepareStatement(sqlDeleteOrders)) {
                stmOrders.setInt(1, users_id);
                stmOrders.executeUpdate();
            }

            try (PreparedStatement stmOrdersNew = c.prepareStatement(sqlDeleteOrdersNew)) {
                stmOrdersNew.setInt(1, users_id);
                stmOrdersNew.executeUpdate();
            }
            
            try (PreparedStatement stmAccounts = c.prepareStatement(sqlDeleteAccounts)) {
                stmAccounts.setInt(1, users_id);
                stmAccounts.executeUpdate();
            }

            // Xóa người dùng chính
            try (PreparedStatement stmUser = c.prepareStatement(sqlDeleteUser)) {
                stmUser.setInt(1, users_id);
                return stmUser.executeUpdate() > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        
    }

    // Get a user by ID
    public Users getUserById(int users_id) {
        String sql = "SELECT * FROM Users WHERE users_id = ?";
        try (PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setInt(1, users_id);
            try (ResultSet rs = stm.executeQuery()) {
                if (rs.next()) {
                    return new Users(
                        rs.getInt("users_id"),
                        rs.getString("users_name"),
                        rs.getString("users_mail"),
                        rs.getString("users_phone"),
                        rs.getString("users_address"),
                        rs.getString("users_password"),
                        rs.getInt("role")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Update a user
    public boolean updateUser(Users user) {
        String sql = "UPDATE Users SET users_name=?, users_mail=?, users_phone=?, users_address=?, users_password=?, role=? WHERE users_id=?";
        try (PreparedStatement stm = c.prepareStatement(sql)) {
            stm.setString(1, user.getUsers_name());
            stm.setString(2, user.getUsers_mail());
            stm.setString(3, user.getUsers_phone());
            stm.setString(4, user.getUsers_address());
            stm.setString(5, user.getUsers_password());
            stm.setInt(6, user.getRole());
            stm.setInt(7, user.getUsers_id());
            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}