<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
%>

<div class="container">
    <div class="row">
        <div class="col-md-6 col-md-offset-3">
            <div class="panel-box">
                <h3>Remove Product</h3>
                <% if (msg != null) { %>
                    <div class="alert alert-info"><%= msg %></div>
                <% } %>
                <form action="RemoveProductSrv" method="post" data-confirm="Remove this product permanently?">
                    <div class="form-group">
                        <label>Product ID</label>
                        <input type="text" name="pid" class="form-control" value="<%= pid != null ? pid : "" %>" required>
                    </div>
                    <button type="submit" class="btn btn-danger">Remove Product</button>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />