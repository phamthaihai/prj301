<%-- 
    Document   : payment
    Created on : Jul 22, 2025, 4:18:41 PM
    Author     : Admin
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Phương thức thanh toán</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f7f7f7;
            padding: 20px;
        }
        .container {
            max-width: 800px;
            margin: auto;
            background-color: #ffffff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px #ccc;
        }
        h2 {
            text-align: center;
            margin-bottom: 30px;
        }
        .payment-methods {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 20px;
        }
        .method {
            text-align: center;
            padding: 15px;
            border: 1px solid #ddd;
            border-radius: 8px;
            transition: 0.3s;
            background-color: #fefefe;
        }
        .method:hover {
            box-shadow: 0px 0px 10px #aaa;
            cursor: pointer;
        }
        .method img {
            max-width: 80px;
            height: auto;
            margin-bottom: 10px;
        }
        .method-name {
            font-size: 16px;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Chọn Phương Thức Thanh Toán</h2>
        <div class="payment-methods">
            <div class="method">
                <img src="https://th.bing.com/th/id/OIP.i-fhh7Ug1sg2jU8AErO9CwHaFX?w=259&h=187&c=7&r=0&o=5&pid=1.7" alt="Thanh toán tiền mặt">
                <div class="method-name">Tiền mặt</div>
            </div>
            <div class="method">
                <img src="https://down-vn.img.susercontent.com/file/d4bbea4570b93bfd5fc652ca82a262a8" alt="Thẻ tín dụng">
                <div class="method-name">Thẻ tín dụng / ghi nợ</div>
            </div>
            <div class="method">
                <img src="https://th.bing.com/th/id/OIP.CfwaV4KaFBMfCFbpg5EJ1AHaHa?w=174&h=180&c=7&r=0&o=5&pid=1.7" alt="Chuyển khoản">
                <div class="method-name">Chuyển khoản ngân hàng</div>
            </div>
            <div class="method">
                <img src="https://th.bing.com/th/id/OIP.V-l9BYEoGF2nzqky5ta0hQHaFj?w=200&h=180&c=7&r=0&o=7&pid=1.7&rm=3" alt="Momo">
                <div class="method-name">Ví Momo</div>
            </div>
            <div class="method">
                <img src="https://th.bing.com/th/id/OIP.m5j2EIiqruEJiS7v4o_ELAHaHa?w=163&h=180&c=7&r=0&o=7&pid=1.7&rm=3" alt="ZaloPay">
                <div class="method-name">ZaloPay</div>
            </div>
        </div>
    </div>
</body>
</html>

