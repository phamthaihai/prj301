/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller.admin;

import dal.DBContext;
import dal.OrderDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.util.List;
import model.Order;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet OrderServlet</title>");  
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderServlet at " + request.getContextPath () + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
try (Connection conn = new DBContext().getConnection()) {
            OrderDAO dao = new OrderDAO(conn);
            List<Order> orders = dao.getAllOrders();
            request.setAttribute("orders", orders);
            request.getRequestDispatcher("/manage-orders.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi hiển thị đơn hàng: " + e.getMessage());
        }    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
String action = request.getParameter("action");

try (Connection conn = new DBContext().getConnection()) {
            OrderDAO dao = new OrderDAO(conn);

            if ("add".equals(action)) {
                int userId = Integer.parseInt(request.getParameter("userId"));
                double total = Double.parseDouble(request.getParameter("totalAmount"));
                String status = request.getParameter("status");

                dao.addOrder(userId, total, status);
            } else if ("update".equals(action)) {
                int orderId = Integer.parseInt(request.getParameter("orderId"));
                double total = Double.parseDouble(request.getParameter("totalAmount"));
                String status = request.getParameter("status");

                dao.updateOrder(orderId, total, status);
            } else if ("delete".equals(action)) {
                int orderId = Integer.parseInt(request.getParameter("orderId"));
                dao.deleteOrder(orderId);
            }

            response.sendRedirect("order");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Lỗi xử lý đơn hàng: " + e.getMessage());
        }
        }

    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
