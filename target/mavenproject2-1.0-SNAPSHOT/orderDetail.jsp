<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.OrderDetail" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    int orderId = (int) request.getAttribute("orderId");
    List<OrderDetail> details = (List<OrderDetail>) request.getAttribute("details");
%>

<h2 style="text-align:center;">📦 Chi tiết đơn hàng #<%= orderId %></h2>

<table border="1" width="100%" style="text-align:center;">
    <tr>
        <th>Sản phẩm</th>
        <th>Màu sắc</th>
        <th>Kích thước</th>
        <th>Số lượng</th>
        <th>Đơn giá</th>
        <th>Thành tiền</th>
    </tr>

   <c:forEach var="d" items="${details}">
    <tr>
        <td>${d.productName}</td>
        <td>${d.color}</td>
        <td>${d.size}</td>
        <td>${d.quantity}</td>
        <td>${d.price}</td>
        <td>${d.price * d.quantity}</td>
    </tr>
</c:forEach>

</table>
