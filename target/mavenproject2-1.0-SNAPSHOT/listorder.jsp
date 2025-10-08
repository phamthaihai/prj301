<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Orders List</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f4f4f4; }
        h2 { color: #333; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background-color: #fff; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        tr:nth-child(even) { background-color: #f9f9f9; }
        tr:hover { background-color: #f1f1f1; }
        .debug { color: #888; font-size: 12px; margin-top: 10px; }
        .message { color: #555; font-style: italic; margin-top: 10px; }
        .error { color: red; font-weight: bold; margin-top: 10px; }
    </style>
</head>
<body>
<h2>Orders List</h2>

<!-- Debug information -->
<p class="debug">
    Debug: ordersList is ${ordersList == null ? 'null' : 'not null'},
    size = ${ordersList != null ? ordersList.size() : 'N/A'}
</p>

<!-- Display error if exists -->
<c:if test="${not empty error}">
    <p class="error">Error: ${error}</p>
</c:if>

<!-- Display message if no orders -->
<c:if test="${not empty message}">
    <p class="message">${message}</p>
</c:if>

<!-- Display orders table if ordersList is not empty -->
<c:if test="${not empty ordersList}">
    <table>
        <tr>
            <th>Order ID</th>
            <th>Product ID</th>
            <th>User ID</th>
            <th>Order Date</th>
            <th>Status</th>
            <th>Total Amount</th>
        </tr>
        <c:forEach var="order" items="${ordersList}">
            <tr>
                <td>${order.order_id}</td>
                <td>${order.pro_id}</td>
                <td>${order.user_id}</td>
                <td><fmt:formatDate value="${order.order_date}" pattern="yyyy-MM-dd"/></td>
                <td>${order.status}</td>
                <td><fmt:formatNumber value="${order.total_amount}" type="currency" currencySymbol="$"/></td>
            </tr>
        </c:forEach>
    </table>
</c:if>
</body>
</html>