/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.user;

import dal.DBContext;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import static java.lang.System.out;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
@WebServlet(name = "cartProduct", urlPatterns = {"/cart"})
public class cartProduct extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        int userId = Integer.parseInt(request.getParameter("userId"));
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet cartProduct</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet cartProduct at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try (Connection conn = DBContext.getConnection()) {
            String action = request.getParameter("action");
            int userId = Integer.parseInt(request.getParameter("userId"));
            if ("list".equals(action)) {
                PreparedStatement stmt = conn.prepareStatement(
                        "SELECT ci.cart_item_id, p.pro_id, p.pro_name, p.pro_price, p.pro_color, p.pro_size, p.pro_description, p.category_id, "
                        + "       ci.quantity, ci.status "
                        + "FROM Cart_Items ci "
                        + "JOIN Product p ON ci.pro_id = p.pro_id "
                        + "JOIN carts c ON ci.cart_id = c.cart_id "
                        + "WHERE c.user_id = ?");
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();

                JSONArray cart = new JSONArray();
                while (rs.next()) {
                    JSONObject item = new JSONObject();
                    item.put("cartItemId", rs.getInt("cart_item_id"));
                    item.put("productId", rs.getInt("pro_id"));
                    item.put("name", rs.getString("pro_name"));
                    item.put("price", rs.getInt("pro_price"));
                    item.put("color", rs.getString("pro_color"));
                    item.put("size", rs.getString("pro_size"));
                    item.put("description", rs.getString("pro_description"));
                    item.put("quantity", rs.getInt("quantity"));
                    item.put("status", rs.getInt("status"));
                    cart.put(item);
                }
                out.print(cart.toString());
                request.setAttribute("cartList", cart);
                request.getRequestDispatcher("cart.jsp").forward(request, response);    

            } else if ("add".equals(action)) {
                int proId = Integer.parseInt(request.getParameter("productId"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));

                PreparedStatement findCartStmt = conn.prepareStatement("SELECT cart_id FROM carts WHERE user_id = ?");
                findCartStmt.setInt(1, userId);
                ResultSet cartRs = findCartStmt.executeQuery();

                int cartId = -1;
                if (cartRs.next()) {
                    cartId = cartRs.getInt("cart_id");
                } else {
                    PreparedStatement createCartStmt = conn.prepareStatement("INSERT INTO carts(user_id) OUTPUT INSERTED.cart_id VALUES(?)");
                    createCartStmt.setInt(1, userId);
                    ResultSet rsNew = createCartStmt.executeQuery();
                    if (rsNew.next()) {
                        cartId = rsNew.getInt(1);
                    }
                }

                PreparedStatement checkStmt = conn.prepareStatement("SELECT quantity FROM Cart_Items WHERE cart_id = ? AND pro_id = ?");
                checkStmt.setInt(1, cartId);
                checkStmt.setInt(2, proId);
                ResultSet checkRs = checkStmt.executeQuery();

                if (checkRs.next()) {
                    PreparedStatement updateStmt = conn.prepareStatement(
                            "UPDATE Cart_Items SET quantity = quantity + ? WHERE cart_id = ? AND pro_id = ?");
                    updateStmt.setInt(1, quantity);
                    updateStmt.setInt(2, cartId);
                    updateStmt.setInt(3, proId);
                    updateStmt.executeUpdate();
                } else {
                    PreparedStatement insertStmt = conn.prepareStatement(
                            "INSERT INTO Cart_Items(cart_id, pro_id, quantity, status) VALUES (?, ?, ?, 1)");
                    insertStmt.setInt(1, cartId);
                    insertStmt.setInt(2, proId);
                    insertStmt.setInt(3, quantity);
                    insertStmt.executeUpdate();
                }

                out.print("{\"status\":\"success\"}");

            } else if ("update".equals(action)) {
                int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                PreparedStatement stmt = conn.prepareStatement("UPDATE Cart_Items SET quantity = ? WHERE cart_item_id = ?");
                stmt.setInt(1, quantity);
                stmt.setInt(2, cartItemId);
                stmt.executeUpdate();
                out.print("{\"status\":\"updated\"}");

            } else if ("delete".equals(action)) {
                int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
                PreparedStatement stmt = conn.prepareStatement("DELETE FROM Cart_Items WHERE cart_item_id = ?");
                stmt.setInt(1, cartItemId);
                stmt.executeUpdate();
                out.print("{\"status\":\"deleted\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
