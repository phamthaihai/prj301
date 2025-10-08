<%-- 
    Document   : login
    Created on : Jul 22, 2025, 3:49:15 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Đăng nhập</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <!-- Bootstrap CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

        <!-- Bootstrap JS -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <link rel="stylesheet" href="CSS/login.css">
    </head>
    <body>

        <!-- Navbar -->
        <nav class="navbar navbar-expand-lg navbar-dark custom-navbar">
            <div class="container">
                <a class="navbar-brand" href="#"> 👜KO PIN SHOP</a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
                    <ul class="navbar-nav me-3">
                        <li class="nav-item"><a class="nav-link" href="index.jsp">Trang chủ</a></li>
                        <li class="nav-item"><a class="nav-link" href="prod.html">Sản phẩm</a></li>
                        <li class="nav-item"><a class="nav-link" href="cart.html">Giỏ hàng</a></li>
                        <li class="nav-item"><a class="nav-link" href="about.html">Giới thiệu</a></li>
                        <li class="nav-item"><a class="nav-link" href="login.jsp">Đăng nhập</a></li>
                    </ul>
                    <div>    
                        <form class="d-flex" role="search">
                            <input class="form-control me-2" type="search" placeholder="Tìm kiếm sản phẩm" aria-label="Search">
                            <button class="btn btn-light" type="submit">Search</button>
                        </form>
                    </div>
                </div>
            </div>
        </nav>

        <!-- Login Form -->
        <div class="login-container">
            <div class="login-form-container">
                <h2 class="text-center mb-4">Đăng nhập</h2>
                <form action="login" method="POST" class="login-form">
                    <label for="username">Tên đăng nhập:</label>
                    <input type="text" id="username" name="email" placeholder="Email/Số điện thoại/Tên đăng nhập" required>

                    <label for="password">Mật khẩu:</label>
                    <input type="password" id="password" name="pass" placeholder="Từ 4 đến 20 kí tự" required>

                    <div class="login-options">
                        <label>
                            <input type="checkbox" name="Save"> Lưu mật khẩu
                        </label><a href="#" class="forgot-password">Quên mật khẩu?</a>
                    </div>

                    <input type="submit" value="Đăng nhập" class="login-button">

                    <div class="create-account">
                        <a href="register.jsp">Tạo tài khoản</a>
                    </div>
                    
                </form>
                
                <h2 style="color:red; margin-top: 10px;">
                        ${requestScope.massage}
                    </h2>
            </div>
        </div>

        <footer>
            <div class="footer-content">
                <p class="copyright">&copy; 2025 KO PIN SHOP. All rights reserved.</p>
                <ul class="footer-links">
                    <li><a href="#">Chính sách bán hàng</a></li>
                    <li><a href="#">Điều khoản dịch vụ</a></li>
                    <li><a href="#">Liên hệ</a></li>
                </ul>
                <p class="address">Địa chỉ: 123 Đường Lạc Long Quân, Quận Tân Bình, TP.HCM</p>
                <p class="contact-info">
                    Email: <a href="mailto:hotro@kopinshop.vn">hotro@kopinshop.vn</a> | Hotline: <a href="tel:0909999999">0909 999 999</a>
                </p>
            </div>
        </footer>

    </body>
</html>
