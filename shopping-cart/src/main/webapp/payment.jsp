<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    if (!"customer".equals(session.getAttribute("usertype"))) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<jsp:include page="header.jsp" />

<%
    double amount = 0.0;
    try {
        if (request.getParameter("amount") != null) {
            amount = Double.parseDouble(request.getParameter("amount"));
        }
    } catch (NumberFormatException ignored) {}
%>

<div class="container">
    <div class="row">
        <div class="col-md-6 col-md-offset-3">
            <div class="panel-box">
                <h3>Payment Summary</h3>
                <p>Amount Payable: <strong>₹<%= String.format("%.2f", amount) %></strong></p>
                <form action="OrderServlet" method="post" data-confirm="Confirm payment and place order?">
                    <input type="hidden" name="amount" value="<%= amount %>">
                    <div class="form-group">
                        <label>Payment Method</label>
                        <select name="method" class="form-control" required>
                            <option value="UPI">UPI</option>
                            <option value="Card">Debit / Credit Card</option>
                            <option value="COD">Cash on Delivery</option>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-success">Pay &amp; Place Order</button>
                    <a href="cartDetails.jsp" class="btn btn-default">Back to Cart</a>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />