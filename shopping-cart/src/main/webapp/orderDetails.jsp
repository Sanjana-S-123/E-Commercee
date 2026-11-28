<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.OrderBean, com.shashi.beans.TransactionBean, com.shashi.service.OrderServiceImpl" %>
<%
    if (!"customer".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String email = (String) session.getAttribute("username");
    String orderMsg = (String) session.getAttribute("orderMessage");
    if (orderMsg != null) {
        session.removeAttribute("orderMessage");
    }
    OrderServiceImpl orderService = new OrderServiceImpl();
    List<OrderBean> orders = orderService.getOrdersByUser(email);
    List<TransactionBean> txns = orderService.getTransactionsByUser(email);
%>

<div class="container">
    <h3>Your Orders</h3>
    <% if (orderMsg != null) { %>
        <div class="alert alert-success"><%= orderMsg %></div>
    <% } %>

    <div class="panel-box">
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Product ID</th>
                    <th>Quantity</th>
                    <th>Amount</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <% if (orders.isEmpty()) { %>
                    <tr><td colspan="5" class="text-center">No orders found.</td></tr>
                <% } else {
                    for (OrderBean o : orders) { %>
                    <tr>
                        <td><%= o.getOrderId() %></td>
                        <td><%= o.getProdId() %></td>
                        <td><%= o.getQuantity() %></td>
                        <td>₹<%= String.format("%.2f", o.getAmount()) %></td>
                        <td><%= o.getShipped() == 1 ? "<span class='label label-success'>Shipped</span>" : "<span class='label label-warning'>Pending</span>" %></td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
    </div>

    <h4>Transactions</h4>
    <div class="panel-box">
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Transaction ID</th>
                    <th>Amount</th>
                    <th>Timestamp</th>
                </tr>
            </thead>
            <tbody>
                <% for (TransactionBean t : txns) { %>
                    <tr>
                        <td><%= t.getTransactionId() %></td>
                        <td>₹<%= String.format("%.2f", t.getAmount()) %></td>
                        <td><%= t.getTransTime() %></td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="footer.jsp" />