<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            margin: 0;
            padding: 0;
            background: #f0f2f5;
        }

        .dashboard-container {
            max-width: 600px;
            margin: 80px auto;
            background: white;
            border-radius: 15px;
            padding: 40px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
            text-align: center;
        }

        h1 {
            color: #333;
            margin-bottom: 30px;
        }

        ul {
            list-style-type: none;
            padding: 0;
        }

        li {
            margin: 15px 0;
        }

        a {
            text-decoration: none;
            font-size: 18px;
            padding: 12px 25px;
            border-radius: 8px;
            background-color: #007bff;
            color: white;
            transition: background-color 0.3s;
            display: inline-block;
            min-width: 200px;
        }

        a:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
    <div class="dashboard-container">
        <h1>Xin chào, Admin!</h1>
        <ul>
            <li><a href="index.jsp">Home</a></li>
            <li><a href="manage-products.jsp">Quản lý sản phẩm</a></li>
            <li><a href="order">Quản lý đơn hàng</a></li>
            <li><a href="UserServlet">Quản lý người dùng</a></li>
        </ul>
    </div>
</body>
</html>
