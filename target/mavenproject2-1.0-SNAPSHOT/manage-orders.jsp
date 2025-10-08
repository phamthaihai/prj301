<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Danh sách đơn hàng</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
            background-color: #f8f8f8;
        }

        h2 {
            color: #007bff;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        a.detail-link {
            color: #007bff;
            text-decoration: none;
            font-weight: bold;
        }

        a.detail-link:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<h2>📦 Danh sách đơn hàng</h2>

<table>
    <thead>
        <tr>
            <th>Mã đơn</th>
            <th>Người đặt</th>
            <th>Ngày đặt</th>
            <th>Tổng tiền</th>
            <th>Trạng thái</th>
            <th>Chi tiết</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach var="order" items="${orders}">
            <tr>
                <td>${order.orderId}</td>
                <td>${order.customerName}</td>
                <td>${order.orderDate}</td>
                <td>${order.totalAmount}</td>
                <td>${order.status}</td>
                <td><a class="detail-link" href="orderDetail?id=${order.orderId}">Xem</a></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>
