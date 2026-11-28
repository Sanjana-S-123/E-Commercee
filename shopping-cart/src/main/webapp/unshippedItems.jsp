<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.OrderBean, com.shashi.service.OrderServiceImpl" %>
<%
    if (!"admin".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String shipMsg = (String) session.getAttribute("shipMessage");
    if (shipMsg != null) {
        session.removeAttribute("shipMessage");
    }
    List<OrderBean> unshipped = new OrderServiceImpl().getOrdersByShipmentStatus(0);
%>

<div class="container">
    <h3>Unshipped Orders</h3>
    <% if (shipMsg != null) { %>
        <div class="alert alert-success"><%= shipMsg %></div>
    <% } %>
    <div class="panel-box">
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Customer</th>
                    <th>Product ID</th>
                    <th>Quantity</th>
                    <th>Amount</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <% if (unshipped.isEmpty()) { %>
                    <tr><td colspan="6" class="text-center">No unshipped orders.</td></tr>
                <% } else {
                    for (OrderBean o : unshipped) { %>
                    <tr>
                        <td><%= o.getOrderId() %></td>
                        <td><%= o.getUserEmail() %></td>
                        <td><%= o.getProdId() %></td>
                        <td><%= o.getQuantity() %></td>
                        <td>₹<%= String.format("%.2f", o.getAmount()) %></td>
                        <td>
                            <form action="ShipmentServlet" method="post">
                                <input type="hidden" name="orderId" value="<%= o.getOrderId() %>">
                                <button type="submit" class="btn btn-xs btn-success">Ship Now</button>
                            </form>
                        </td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="footer.jsp" />