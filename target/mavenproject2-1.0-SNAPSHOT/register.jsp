<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đăng ký</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="CSS/signin.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head> 
    <body>

        <nav class="navbar navbar-expand-lg navbar-dark custom-navbar">
            <div class="container">
                <a class="navbar-brand" href="#">👜 KO PIN SHOP</a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                    <span class="navbar-toggler-icon"></span>
                </button>

                <div class="collapse navbar-collapse justify-content-between align-items-center" id="navbarNav">
                    <ul class="navbar-nav mx-auto">
                        <li class="nav-item"><a class="nav-link" href="index.jsp">Trang chủ</a></li>
                        <li class="nav-item"><a class="nav-link" href="prod.html">Sản phẩm</a></li>
                        <li class="nav-item"><a class="nav-link" href="cart.html">Giỏ hàng</a></li>
                        <li class="nav-item"><a class="nav-link" href="about.html">Giới thiệu</a></li>
                        <li class="nav-item"><a class="nav-link" href="login.jsp">Đăng nhập</a></li>
                    </ul>

                    <form class="search-box" role="search">
                        <input type="text" placeholder="Tìm kiếm sản phẩm">
                        <button type="submit">Search</button>
                    </form>
                </div>
            </div>
        </nav>

        <div class="main-content">
            <div class="form-wrapper">
                <div class="title-container">
                    <h1>Đăng ký</h1>
                </div>

                <div class="form-container">
                    <form action="register" method="POST" class="form-signin">
                        <label>Họ và tên:</label>
                        <input class="form-name" type="text" name="fullname" placeholder="Nhập tên của bạn" required 
                               oninvalid="this.setCustomValidity('Vui lòng nhập đầy đủ họ và tên của bạn.')" 
                               oninput="this.setCustomValidity('')" /> <br>



                        <label>Tên đăng nhập:</label>
                        <input class="form-username" type="email" name="email" placeholder="Email/Số điện thoại/Tên đăng nhập" required /> <br>

                        <label>Mật khẩu:</label>
                        <input class="form-pass" type="password" name="password" placeholder="Từ 4 đến 20 kí tự" required /> <br>


                        <input type="submit" value="Đăng ký" class="submit-btn" />
                    </form>
                    <h2 style="color:red; margin-top: 10px;">
                        ${requestScope.msg}
                    </h2>
                </div>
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
                    Email: <a href="mailto:hotro@kopinshop.vn">hotro@kopinshop.vn</a> | 
                    Hotline: <a href="tel:0909999999">0909 999 999</a>
                </p>
            </div>
        </footer>

    </body>
</html>
