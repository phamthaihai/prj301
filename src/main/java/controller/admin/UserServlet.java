/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dal.MemberDAO;
import dal.UserDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;
import model.Member;
import model.UserProfile;
import model.Users;

/**
 *
 * @author Admin
 */
public class UserServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list"; // Default action is to list users
        }

        switch (action) {
            case "list":
                listUsers(request, response);
                break;
            case "delete":
                deleteUser(request, response);
                break;
            case "showEditForm":
                showEditForm(request, response);
                break;
            default:
                listUsers(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        request.setCharacterEncoding("UTF-8");

        switch (action) {
            case "add":
                insertUser(request, response);
                break;
            case "update":
                updateUser(request, response);
                break;
            default:
                listUsers(request, response);
                break;
        }
    }

    private void listUsers(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Users> listUsers = userDAO.getAllUsers();
        request.setAttribute("listUsers", listUsers);
        request.getRequestDispatcher("manage-users.jsp").forward(request, response);
    }

    private void deleteUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int users_id = Integer.parseInt(request.getParameter("id"));
        userDAO.deleteUser(users_id);
        response.sendRedirect("UserServlet?action=list");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int users_id = Integer.parseInt(request.getParameter("id"));
        Users existingUser = userDAO.getUserById(users_id);

        request.setAttribute("userToEdit", existingUser);
        request.getRequestDispatcher("manage-users.jsp").forward(request, response);
    }

    private void insertUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name ="Hello" +" " + request.getParameter("users_name");
        String mail = request.getParameter("users_mail");
        String password = request.getParameter("users_password");
        String address = request.getParameter("users_address");
        String phone = "1234";
        
       

        int role = Integer.parseInt(request.getParameter("role"));

        Users newUser = new Users(0, name, mail, phone, address, password, role);
        userDAO.addUser(newUser);
        response.sendRedirect("UserServlet?action=list");
    }

    private void updateUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int users_id = Integer.parseInt(request.getParameter("users_id"));
        String name = request.getParameter("users_name");
        String mail = request.getParameter("users_mail");
        String phone = request.getParameter("users_phone");
        String address = request.getParameter("users_address");
        String password = request.getParameter("users_password");

        int role = Integer.parseInt(request.getParameter("role"));

        Users existingUser = userDAO.getUserById(users_id);

        if (password == null || password.trim().isEmpty()) {

            password = existingUser.getUsers_password();
        }

        Users userToUpdate = new Users(users_id, name, mail, phone, address, password, role);
        userDAO.updateUser(userToUpdate);

        response.sendRedirect("UserServlet?action=list");
    }
}
