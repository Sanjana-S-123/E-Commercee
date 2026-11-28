<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.OrderBean, com.shashi.service.OrderServiceImpl" %>
<%
    if (!"admin".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<% List<OrderBean> shipped = new OrderServiceImpl().getOrdersByShipmentStatus(1); %>

<div class="container">
    <h3>Shipped Orders</h3>
    <div class="panel-box">
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Customer</th>
                    <th>Product ID</th>
                    <th>Quantity</th>
                    <th>Amount</th>
                </tr>
            </thead>
            <tbody>
                <% if (shipped.isEmpty()) { %>
                    <tr><td colspan="5" class="text-center">No shipped orders yet.</td></tr>
                <% } else {
                    for (OrderBean o : shipped) { %>
                    <tr>
                        <td><%= o.getOrderId() %></td>
                        <td><%= o.getUserEmail() %></td>
                        <td><%= o.getProdId() %></td>
                        <td><%= o.getQuantity() %></td>
                        <td>₹<%= String.format("%.2f", o.getAmount()) %></td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="footer.jsp" />