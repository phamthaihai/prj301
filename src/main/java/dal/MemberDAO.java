/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Member;

/**
 *
 * @author Admin
 */
public class MemberDAO extends DBContext {

    private final String GET_ALL_MEMMBER = "select * from Accounts";
    private final String ADD_MEMBER = "INSERT INTO Users (Fullname, Email, Password, role, Status) VALUES (?, ?, ?, ?, ?)";
    private final String GET_ACCOUNT_BY_ID = "SELECT * FROM Accounts WHERE users_id = ?";
    private final String DELETE_ACCOUNT = "DELETE FROM Accounts WHERE users_id = ?";
    private final String UPDATE_ACCOUNT = "UPDATE Accounts SET Fullname=?, Email=?, role=?, Status=? WHERE account_id=?";
    private final String CHECK_EMAIL = "select * from Accounts where Email like ?";
    private final String LOGIN_MEMBER = "select * from Accounts where Email like ? and Password like ?";
    private final String REGISTER_MEMBER
            = "INSERT INTO Accounts (Fullname, Email, Password, role, Status, users_id) VALUES (?, ?, ?, ?, ?, ?)";

    public List<Member> getAllMember() {
        try {
            PreparedStatement stm = c.prepareStatement(GET_ALL_MEMMBER);
            ResultSet rs = stm.executeQuery();

            List<Member> listMember = new ArrayList();

            while (rs.next()) {
                listMember.add(new Member(rs.getString("Email"),
                        rs.getString("Password"),
                        rs.getString("Status"),
                        rs.getString("Fullname"),
                        rs.getInt("role"),
                        rs.getInt("users_id")));
            }
            System.out.println("Kích thước danh sách: " + listMember.size()); // In ra để kiểm tra
            return listMember;
            
    
        } catch (Exception e) {
            return null;
        }
       

    }

    

    public int createNewUser() {
        String sql = "INSERT INTO Users DEFAULT VALUES; SELECT SCOPE_IDENTITY();";

        try {
            PreparedStatement stm = c.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1; // lỗi
    }

    private boolean checkEmail(String email) {
        try {
            PreparedStatement stm = c.prepareStatement(CHECK_EMAIL);
            stm.setString(1, email);

            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Member login(String Email, String Password) {
        try {
            PreparedStatement stm = c.prepareStatement(LOGIN_MEMBER);
            stm.setString(1, Email);
            stm.setString(2, Password);
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                return new Member(
                        rs.getString("Email"),
                        rs.getString("Password"),
                        rs.getString("Status"),
                        rs.getString("FullName"),
                        rs.getInt("role"),
                        rs.getInt("users_id")
                );

            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public boolean register(String Email, String Password, String Fullname, int role, String Status) {
        if (checkEmail(Email)) {
            return false;
        }
        int users_id = createNewUser();

        if (users_id == -1) {
            return false;
        }
        try {
            PreparedStatement stm = c.prepareStatement(REGISTER_MEMBER);
            stm.setString(1, Fullname);
            stm.setString(2, Email);
            stm.setString(3, Password);
            stm.setInt(4, role);
            stm.setString(5, Status);
            stm.setInt(6, users_id);

            int check = stm.executeUpdate();
            if (check == 1) {
                return true;
            }
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        MemberDAO memberDao = new MemberDAO();
//        memberDao.register("hai@gmail", "hai123", "pham thai hai", "user", "active");
////        System.out.println(memberDao.login("a.nguyen@example.com","password123"));
        List<Member> members = memberDao.getAllMember();
        for (Member member : members) {
            System.out.println(member.toString());
//                System.out.println("Status từ DB: '" + member.getStatus() + "'");

        }
    }
}
