<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<jsp:include page="header.jsp" />

<%
    String msg = (String) request.getAttribute("message");
    if (msg == null) {
        msg = request.getParameter("message");
    }
%>

<div class="container">
    <div class="row">
        <div class="col-md-6 col-md-offset-3">
            <div class="panel-box">
                <h3>Login</h3>
                <% if (msg != null && !msg.isEmpty()) { %>
                    <div class="alert alert-warning"><%= msg %></div>
                <% } %>
                <form action="LoginSrv" method="post">
                    <div class="form-group">
                        <label>Login As</label>
                        <select name="usertype" class="form-control" required>
                            <option value="customer">Customer</option>
                            <option value="admin">Admin</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Email / Username</label>
                        <input type="text" name="username" class="form-control" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-success">Login</button>
                    <a href="register.jsp" class="btn btn-link">New customer? Register</a>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />