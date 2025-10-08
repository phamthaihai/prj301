<%-- 
    Document   : index
    Created on : Aug 28, 2025, 12:17:27 AM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>KO PIN SHOP</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            body {
                font-family: 'Arial', sans-serif;
                background-color: #f8f9fa;
                padding: 30px;
            }
            .footer-content {
                background: linear-gradient(to right, #4b0082, #800080);
                color: white;
                padding: 40px;
                border-radius: 10px;
                text-align: center;
            }
            a {
                color: #ffc0cb;
                text-decoration: none;
                margin: 0 10px;
            }
            a:hover {
                text-decoration: underline;
            }
            body {
                font-family: 'Arial', sans-serif;
                background-color: #F4F4F4;
            }

            .navbar {
                background: linear-gradient(to right, #4b0082, #800080);
            }

            .navbar-brand img {
                height: 40px;
            }

            .banner img {
                width: 100%;
                border-radius: 10px;
            }

            .flash-sale {
                background-color: #fff;
                padding: 20px;
                border-radius: 10px;
                margin-top: 20px;
            }

            .sale-title {
                font-size: 24px;
                font-weight: bold;
                color: #800080;
                margin-bottom: 15px;
            }

            .product-card {
                background: white;
                border: 1px solid #eee;
                border-radius: 10px;
                padding: 10px;
                text-align: center;
            }

            .product-card img {
                width: 100%;
                height: 200px;
                object-fit: cover;
                margin-bottom: 10px;
            }

            .discount-badge {
                position: absolute;
                top: 10px;
                right: 10px;
                background-color: orange;
                color: white;
                padding: 5px 10px;
                border-radius: 10px;
                font-size: 14px;
            }

            .search-icon {
                color: white;
                font-size: 20px;
                margin-left: 15px;
            }
            .banner img {
                width: 70%;
                max-width: 600px;
                height: auto;
                display: block;
            }

            .khung {
                background-color: white;
            }
        </style>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>

        <nav class="navbar navbar-expand-lg navbar-dark">
            <div class="container">
                <a class="navbar-brand" href="index.jsp"> 👜KO PIN SHOP</a>
                <div class="collapse navbar-collapse justify-content-end">
                    <ul class="navbar-nav">
                        <li class="nav-item"><a class="nav-link" href="index.jsp">Trang chủ</a></li>
                        <li class="nav-item"><a class="nav-link" href="prod.html">Sản phẩm</a></li>
                        <li class="nav-item"><a class="nav-link" href="cart.jsp">Giỏ hàng</a></li>
                        <li class="nav-item"><a class="nav-link" href="about.jsp">Giới thiệu</a></li>



                    </ul>
                </div>
                <div class="content-search">
                    <form>
                        <input type="text" placeholder="Search Tour">
                        <button type="submit">Search</button>
                    </form>
                </div>
                <div>
                    <ul class="navbar-nav">
                        <%
                     String username = (String) session.getAttribute("fullname");
                     if (username != null) {
                         
                        %>
                        <li class="nav-item user-greeting">
                            <span class="nav-link text-white">Xin chào, <%= username %>!</span>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="index.html">Đăng xuất</a>
                        </li>
                        <%
                            } else {
                               
                        %>
                        <li class="nav-item">
                            <a class="nav-link" href="login.jsp">Đăng nhập</a>
                        </li>
                        <%
                            }
                        %> 
                    </ul>


                </div>
            </div>
        </nav>

        <div class="container mt-4 khung">
            <div id="bannerCarousel" class="carousel slide mx-auto" data-bs-ride="carousel" style="max-width: 800px;">
                <div class="carousel-inner">
                    <div class="carousel-item active">
                        <img src="https://gubag.vn/wp-content/uploads/2022/05/balo-dung-laptop-cong-so-gubag-gb-bl46-1.jpg" class="d-block w-100" alt="Banner 1">
                    </div>
                    <div class="carousel-item">
                        <img src="https://down-vn.img.susercontent.com/file/7ba66cb70fab61c2c7aba9c6554c7e2c" class="d-block w-100" alt="Banner 2">
                    </div>
                    <div class="carousel-item">
                        <img src="https://bizweb.dktcdn.net/100/519/971/products/balo-tieu-hoc-mau-giao-dep-44.png?v=1719112103803" class="d-block w-100" alt="Banner 3">
                    </div>
                </div>

                <button class="carousel-control-prev" type="button" data-bs-target="#bannerCarousel" data-bs-slide="prev">
                    <span class="carousel-control-prev-icon"></span>
                </button>
                <button class="carousel-control-next" type="button" data-bs-target="#bannerCarousel" data-bs-slide="next">
                    <span class="carousel-control-next-icon"></span>
                </button>
            </div>
        </div>

        <div class="container flash-sale">
            <div class="sale-title">🔥 GIẢM GIÁ THẦN TỐC</div>
            <div class="row">
                <div class="col-md-3 mb-4">
                    <div class="product-card position-relative">
                        <span class="discount-badge">-30%</span>
                        <img src="https://minhduc.com.vn/vn/images/sanpham/shop_1557474678_shop_1555043656_balo-may-anh-Camera-Bag-Laptop-Travel-Backpack-878-minhduc.com.vn.jpg.jpg.jpg" alt="Sách 1">
                        <h6></h6>
                        <p class="text-danger">99.000đ</p>
                    </div>
                </div>

                <div class="col-md-3 mb-4">
                    <div class="product-card position-relative">
                        <span class="discount-badge">-21%</span>
                        <img src="https://ngocminhcamera.vn/wp-content/uploads/2020/03/balo-may-anh-case-logic-206-1-800x800-2.jpg" alt="Sách 2">
                        <h6> </h6>
                        <p class="text-danger">279.000đ</p>
                    </div>
                </div>

                <div class="col-md-3 mb-4">
                    <div class="product-card position-relative">
                        <span class="discount-badge">-35%</span>
                        <img src="https://imagedelivery.net/ZeGtsGSjuQe1P3UP_zk3fQ/374feebc-6f21-4fab-3a62-2b735a4fd700/storedata" alt="Sách 3">
                        <h6></h6>
                        <p class="text-danger">255.000đ</p>
                    </div>
                </div>

                <div class="col-md-3 mb-4">
                    <div class="product-card position-relative">
                        <span class="discount-badge">-15%</span>
                        <img src="https://hlstudio.vn/wp-content/uploads/2023/11/balo-may-anh-eirmai-dc311b-4.jpg" alt="Sách 4">
                        <h6></h6>
                        <p class="text-danger">220.000đ</p>
                    </div>
                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        <div class="footer-content">
            <h2>KO PIN SHOP</h2>
            <p>&copy; 2025 KO PIN SHOP. All rights reserved.</p>
            <p>
                <a href="#">Chính sách bảo mật</a> |
                <a href="#">Điều khoản dịch vụ</a> |
                <a href="#">Liên hệ</a>
            </p>
            <p>Địa chỉ: 123 Đường Lạc Long Quân, Quận Tân Bình, TP.HCM</p>
            <p>Email: hotro@kopinshop.vn | Hotline: 0909 999 999</p>
        </div>

    </body>
</html>
