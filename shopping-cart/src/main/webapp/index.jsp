<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.ProductBean, com.shashi.service.ProductServiceImpl" %>
<jsp:include page="header.jsp" />

<%
    String search = request.getParameter("search");
    String type = request.getParameter("type");
    List<ProductBean> products = new ProductServiceImpl().searchOrFilterProducts(search, type);
%>

<div class="container">
    <h3>Available Products</h3>
    <div class="row">
        <% if (products.isEmpty()) { %>
            <div class="col-xs-12"><div class="alert alert-info">No products match your filter.</div></div>
        <% } else {
            for (ProductBean p : products) { %>
            <div class="col-sm-6 col-md-3">
                <div class="product-card">
                    <img src="ShowImage?pid=<%= p.getProdId() %>" alt="<%= p.getProdName() %>">
                    <h4><%= p.getProdName() %></h4>
                    <p class="text-muted"><%= p.getProdInfo() %></p>
                    <p><strong>₹<%= String.format("%.2f", p.getProdPrice()) %></strong></p>
                    <p>Stock: <%= p.getProdQuantity() %></p>
                    <a href="login.jsp?message=Please login to add items to cart." class="btn btn-primary btn-sm">Add to Cart</a>
                </div>
            </div>
        <% } } %>
    </div>
</div>

<jsp:include page="footer.jsp" />