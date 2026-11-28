<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.shashi.beans.ProductBean, com.shashi.service.ProductServiceImpl" %>
<%
    if (!"admin".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<% List<ProductBean> products = new ProductServiceImpl().getAllProducts(); %>

<div class="container">
    <h3>Inventory Stock</h3>
    <div class="panel-box">
        <table class="table table-bordered table-striped">
            <thead>
                <tr>
                    <th>Product ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Quantity</th>
                </tr>
            </thead>
            <tbody>
                <% for (ProductBean p : products) { %>
                    <tr>
                        <td><%= p.getProdId() %></td>
                        <td><%= p.getProdName() %></td>
                        <td><%= p.getProdType() %></td>
                        <td>₹<%= String.format("%.2f", p.getProdPrice()) %></td>
                        <td><%= p.getProdQuantity() %></td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="footer.jsp" />