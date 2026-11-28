<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.ProductBean, com.shashi.service.ProductServiceImpl" %>
<%
    if (!"admin".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp?message=Admin access required.");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    List<ProductBean> products = new ProductServiceImpl().searchOrFilterProducts(
            request.getParameter("search"), request.getParameter("type"));
%>

<div class="container">
    <h3>Admin — Product Catalog</h3>
    <div class="row">
        <% for (ProductBean p : products) { %>
            <div class="col-sm-6 col-md-3">
                <div class="product-card">
                    <img src="ShowImage?pid=<%= p.getProdId() %>" alt="<%= p.getProdName() %>">
                    <h4><%= p.getProdName() %></h4>
                    <p><%= p.getProdInfo() %></p>
                    <p><strong>₹<%= String.format("%.2f", p.getProdPrice()) %></strong></p>
                    <p>Stock: <%= p.getProdQuantity() %></p>
                    <a href="updateProduct.jsp?pid=<%= p.getProdId() %>" class="btn btn-xs btn-warning">Update</a>
                    <a href="removeProduct.jsp?pid=<%= p.getProdId() %>" class="btn btn-xs btn-danger">Remove</a>
                </div>
            </div>
        <% } %>
    </div>
</div>

<jsp:include page="footer.jsp" />