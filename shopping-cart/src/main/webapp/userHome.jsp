<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.ProductBean, com.shashi.service.ProductServiceImpl" %>
<%
    String role = (String) session.getAttribute("usertype");
    if (!"customer".equals(role)) {
        response.sendRedirect("login.jsp?message=Please login as a customer.");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String cartMsg = (String) session.getAttribute("cartMessage");
    if (cartMsg != null) {
        session.removeAttribute("cartMessage");
    }
    String search = request.getParameter("search");
    String type = request.getParameter("type");
    List<ProductBean> products = new ProductServiceImpl().searchOrFilterProducts(search, type);
%>

<div class="container">
    <h3>Welcome, <%= session.getAttribute("username") %></h3>
    <% if (cartMsg != null) { %>
        <div class="alert alert-success"><%= cartMsg %></div>
    <% } %>
    <div class="row">
        <% for (ProductBean p : products) { %>
            <div class="col-sm-6 col-md-3">
                <div class="product-card">
                    <img src="ShowImage?pid=<%= p.getProdId() %>" alt="<%= p.getProdName() %>">
                    <h4><%= p.getProdName() %></h4>
                    <p class="text-muted"><%= p.getProdInfo() %></p>
                    <p><strong>₹<%= String.format("%.2f", p.getProdPrice()) %></strong></p>
                    <p>Available: <%= p.getProdQuantity() %></p>
                    <% if (p.getProdQuantity() > 0) { %>
                        <a href="AddtoCart?pid=<%= p.getProdId() %>&qty=1" class="btn btn-primary btn-sm">Add to Cart</a>
                    <% } else { %>
                        <button class="btn btn-default btn-sm" disabled>Out of Stock</button>
                    <% } %>
                </div>
            </div>
        <% } %>
    </div>
</div>

<jsp:include page="footer.jsp" />