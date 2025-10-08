
<%@page import="model.Users"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Quản lý Người dùng</title>
        <style>
            table, th, td {
                border: 1px solid black;
                border-collapse: collapse;
                padding: 8px;
            }
            form {
                margin-bottom: 20px;
            }
            .edit-form {
                border: 1px solid #ccc;
                padding: 15px;
            }
        </style>
    </head>
    <body>
        <h1>Quản lý Tài khoản Người Dùng</h1>

        <% 
            Users userToEdit = (Users) request.getAttribute("userToEdit");
            boolean isEditMode = (userToEdit != null);
        %>

        <div class="edit-form">
            <h2><%= isEditMode ? "Sửa Người dùng" : "Thêm Người dùng mới" %></h2>
            <form action="UserServlet" method="post">
                <input type="hidden" name="action" value="<%= isEditMode ? "update" : "add" %>">
                <% if (isEditMode) { %>
                <input type="hidden" name="users_id" value="<%= userToEdit.getUsers_id() %>">
                <% } %>

                <label for="users_name">Tên đầy đủ:</label>
                <input type="text" id="users_name" name="users_name" value="<%= isEditMode ? userToEdit.getUsers_name() : "" %>" required><br><br>

                <label for="users_mail">Email:</label>
                <input type="email" id="users_mail" name="users_mail" value="<%= isEditMode ? userToEdit.getUsers_mail() : "" %>" required><br><br>

                <label for="users_phone">Số điện thoại:</label>
                <input type="text" id="users_phone" name="users_phone" value="<%= isEditMode ? userToEdit.getUsers_phone() : "" %>" required><br><br>

                <label for="users_address">Địa chỉ:</label>
                <input type="text" id="users_address" name="users_address" value="<%= isEditMode ? userToEdit.getUsers_address() : "" %>" required><br><br>

                <label for="users_password">Mật khẩu:</label>
                <input type="text" id="users_password" name="users_password" value="<%= isEditMode ? userToEdit.getUsers_password() : "" %>" required><br><br>

                <label for="role">Vai trò:</label>
                <select id="role" name="role">
                    <option value="1" <%= isEditMode && "1".equals(userToEdit.getRole()) ? "selected" : "" %>>1</option>
                    <option value="2" <%= isEditMode && "2".equals(userToEdit.getRole()) ? "selected" : "" %>>2</option>
                </select><br><br>

                <button type="submit"><%= isEditMode ? "Cập nhật" : "Thêm mới" %></button>
                <% if (isEditMode) { %>
                <a href="UserServlet?action=list"><button type="button">Hủy</button></a>
                <% } %>
            </form>
        </div>

        <hr>

        <h2>Danh sách Người dùng</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Tên đầy đủ</th>
                    <th>Email</th>
                    <th>Số điện thoại</th>
                    <th>Địa chỉ</th>
                    <th>Mật khẩu</th>
                    <th>Vai trò</th>
                    
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Users> listUsers = (List<Users>) request.getAttribute("listUsers");
                    if (listUsers != null) {
                        for (Users user : listUsers) {
                %>
                <tr>
                    <td><%= user.getUsers_id() %></td>
                    <td><%= user.getUsers_name() %></td>
                    <td><%= user.getUsers_mail() %></td>
                    <td><%= user.getUsers_phone() %></td>
                    <td><%= user.getUsers_address() %></td>
                    <td><%= user.getUsers_password() %></td>
                    <td><%= user.getRole() %></td>
                    <td>
                    <td>
                        <a href="UserServlet?action=showEditForm&id=<%= user.getUsers_id() %>" style="text-decoration:none;">Sửa</a>
                        <a href="UserServlet?action=delete&id=<%= user.getUsers_id() %>" onclick="return confirm('Bạn có chắc chắn muốn xóa không?');" style="text-decoration:none;">Xóa</a>
                    </td></td>
                </tr>
                <% 
                        }
                    }
                %>
            </tbody>
        </table>
            <ul>
                <li> <a href="Admin.jsp">Quay lại</a></li>
            </ul>
    </body>
</html>