<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.shashi.beans.UserBean, com.shashi.service.UserServiceImpl" %>
<%
    if (!"customer".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    String email = (String) session.getAttribute("username");
    UserBean user = new UserServiceImpl().getUserByEmail(email);
%>

<div class="container">
    <div class="row">
        <div class="col-md-6 col-md-offset-3">
            <div class="panel-box">
                <h3>Customer Profile</h3>
                <% if (user != null) { %>
                    <p><strong>Name:</strong> <%= user.getName() %></p>
                    <p><strong>Email:</strong> <%= user.getEmail() %></p>
                    <p><strong>Mobile:</strong> <%= user.getMobile() %></p>
                    <p><strong>Address:</strong> <%= user.getAddress() %></p>
                    <p><strong>Pincode:</strong> <%= user.getPincode() %></p>
                <% } %>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />