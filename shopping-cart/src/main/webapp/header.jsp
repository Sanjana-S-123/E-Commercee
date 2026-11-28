<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.shashi.service.CartServiceImpl" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Elysian Electronics</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</head>
<body>
<div class="top-banner">
    <h2>Elysian Electronics</h2>
    <p>We specialize in Electronics</p>
    <form class="form-inline" action="index.jsp" method="get">
        <input type="text" class="form-control" size="45" name="search"
               value="<%= request.getParameter("search") != null ? request.getParameter("search") : "" %>"
               placeholder="Search Items">
        <button type="submit" class="btn btn-danger">Search</button>
    </form>
</div>

<%
    String userType = (String) session.getAttribute("usertype");
    String userName = (String) session.getAttribute("username");
%>
<nav class="navbar navbar-default">
    <div class="container-fluid">
        <div class="navbar-header">
            <a class="navbar-brand" href="<%= "admin".equals(userType) ? "adminViewProduct.jsp" : "index.jsp" %>">Shopping Center</a>
        </div>
        <ul class="nav navbar-nav navbar-right">
            <% if (userType == null) { %>
                <li><a href="login.jsp">Login</a></li>
                <li><a href="register.jsp">Register</a></li>
                <li><a href="index.jsp">Products</a></li>
                <li class="dropdown">
                    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Category <span class="caret"></span></a>
                    <ul class="dropdown-menu">
                        <li><a href="index.jsp?type=mobile">Mobiles</a></li>
                        <li><a href="index.jsp?type=tv">TVs</a></li>
                        <li><a href="index.jsp?type=laptop">Laptops</a></li>
                        <li><a href="index.jsp?type=speaker">Speakers</a></li>
                    </ul>
                </li>
            <% } else if ("customer".equals(userType)) {
                int notf = new CartServiceImpl().getCartCount(userName);
            %>
                <li><a href="userHome.jsp">Products</a></li>
                <li class="dropdown">
                    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Category <span class="caret"></span></a>
                    <ul class="dropdown-menu">
                        <li><a href="userHome.jsp?type=mobile">Mobiles</a></li>
                        <li><a href="userHome.jsp?type=tv">TVs</a></li>
                        <li><a href="userHome.jsp?type=laptop">Laptops</a></li>
                        <li><a href="userHome.jsp?type=speaker">Speakers</a></li>
                    </ul>
                </li>
                <li><a href="cartDetails.jsp">Cart <span class="badge"><%= notf %></span></a></li>
                <li><a href="orderDetails.jsp">Orders</a></li>
                <li><a href="userProfile.jsp">Profile</a></li>
                <li><a href="./LogoutSrv">Logout</a></li>
            <% } else { %>
                <li><a href="adminViewProduct.jsp">Products</a></li>
                <li><a href="adminStock.jsp">Stock</a></li>
                <li><a href="shippedItems.jsp">Shipped</a></li>
                <li><a href="unshippedItems.jsp">Orders</a></li>
                <li class="dropdown">
                    <a class="dropdown-toggle" data-toggle="dropdown" href="#">Update Items <span class="caret"></span></a>
                    <ul class="dropdown-menu">
                        <li><a href="addProduct.jsp">Add Product</a></li>
                        <li><a href="removeProduct.jsp">Remove Product</a></li>
                        <li><a href="updateProduct.jsp">Update Product</a></li>
                    </ul>
                </li>
                <li><a href="./LogoutSrv">Logout</a></li>
            <% } %>
        </ul>
    </div>
</nav>