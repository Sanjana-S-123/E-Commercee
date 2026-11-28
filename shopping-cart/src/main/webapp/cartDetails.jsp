<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.CartBean, com.shashi.beans.ProductBean, com.shashi.service.CartServiceImpl, com.shashi.service.ProductServiceImpl" %>
<%
    if (!"customer".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String email = (String) session.getAttribute("username");
    String cartMsg = (String) session.getAttribute("cartMessage");
    if (cartMsg != null) {
        session.removeAttribute("cartMessage");
    }
    List<CartBean> cartItems = new CartServiceImpl().getCartItems(email);
    ProductServiceImpl prodService = new ProductServiceImpl();
    double grandTotal = 0.0;
%>

<div class="container">
    <h3>Shopping Cart</h3>
    <% if (cartMsg != null) { %>
        <div class="alert alert-info"><%= cartMsg %></div>
    <% } %>

    <% if (cartItems.isEmpty()) { %>
        <div class="alert alert-warning">Your cart is empty. <a href="userHome.jsp">Browse products</a></div>
    <% } else { %>
        <div class="panel-box">
            <table class="table table-bordered table-hover">
                <thead>
                    <tr>
                        <th>Product</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Subtotal</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (CartBean item : cartItems) {
                        ProductBean p = prodService.getProductById(item.getProdId());
                        if (p == null) continue;
                        double subtotal = p.getProdPrice() * item.getQuantity();
                        grandTotal += subtotal;
                    %>
                    <tr>
                        <td><%= p.getProdName() %> (<%= p.getProdId() %>)</td>
                        <td>₹<%= String.format("%.2f", p.getProdPrice()) %></td>
                        <td>
                            <form action="UpdateToCart" method="post" class="form-inline">
                                <input type="hidden" name="pid" value="<%= p.getProdId() %>">
                                <input type="number" name="qty" value="<%= item.getQuantity() %>" min="0" max="<%= p.getProdQuantity() %>" class="form-control input-sm" style="width:80px;">
                                <button type="submit" class="btn btn-xs btn-info">Update</button>
                            </form>
                        </td>
                        <td>₹<%= String.format("%.2f", subtotal) %></td>
                        <td>
                            <form action="UpdateToCart" method="post">
                                <input type="hidden" name="pid" value="<%= p.getProdId() %>">
                                <input type="hidden" name="qty" value="0">
                                <button type="submit" class="btn btn-xs btn-danger">Remove</button>
                            </form>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
            <h4>Grand Total: <strong>₹<%= String.format("%.2f", grandTotal) %></strong></h4>
            <a href="payment.jsp?amount=<%= grandTotal %>" class="btn btn-success">Proceed to Payment</a>
        </div>
    <% } %>
</div>

<jsp:include page="footer.jsp" />