<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.shashi.beans.ProductBean, com.shashi.service.ProductServiceImpl" %>
<%
    if (!"admin".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String msg = (String) request.getAttribute("message");
    String pid = request.getParameter("pid");
    ProductBean prod = pid != null ? new ProductServiceImpl().getProductById(pid) : null;
%>

<div class="container">
    <div class="row">
        <div class="col-md-6 col-md-offset-3">
            <div class="panel-box">
                <h3>Update Product</h3>
                <% if (msg != null) { %>
                    <div class="alert alert-info"><%= msg %></div>
                <% } %>
                <form action="UpdateProductSrv" method="post" enctype="multipart/form-data">
                    <div class="form-group">
                        <label>Product ID</label>
                        <input type="text" name="pid" class="form-control" value="<%= prod != null ? prod.getProdId() : "" %>" required>
                    </div>
                    <div class="form-group">
                        <label>Product Name</label>
                        <input type="text" name="name" class="form-control" value="<%= prod != null ? prod.getProdName() : "" %>" required>
                    </div>
                    <div class="form-group">
                        <label>Category</label>
                        <input type="text" name="type" class="form-control" value="<%= prod != null ? prod.getProdType() : "" %>" required>
                    </div>
                    <div class="form-group">
                        <label>Description</label>
                        <textarea name="info" class="form-control" rows="2" required><%= prod != null ? prod.getProdInfo() : "" %></textarea>
                    </div>
                    <div class="form-group">
                        <label>Price (₹)</label>
                        <input type="number" step="0.01" name="price" class="form-control" value="<%= prod != null ? prod.getProdPrice() : "" %>" required>
                    </div>
                    <div class="form-group">
                        <label>Quantity</label>
                        <input type="number" name="quantity" class="form-control" value="<%= prod != null ? prod.getProdQuantity() : "" %>" required>
                    </div>
                    <div class="form-group">
                        <label>New Image (optional)</label>
                        <input type="file" name="image" accept="image/*" class="form-control">
                    </div>
                    <button type="submit" class="btn btn-warning">Update Product</button>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />