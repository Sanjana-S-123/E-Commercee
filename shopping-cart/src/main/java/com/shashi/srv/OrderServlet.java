package com.shashi.srv;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.shashi.service.OrderServiceImpl;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String userEmail = session != null ? (String) session.getAttribute("username") : null;
        if (userEmail == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        double amount = 0.0;
        try {
            if (req.getParameter("amount") != null) {
                amount = Double.parseDouble(req.getParameter("amount"));
            }
        } catch (NumberFormatException ignored) {}

        String status = new OrderServiceImpl().placeOrder(userEmail, amount);
        session.setAttribute("orderMessage", status);
        resp.sendRedirect("orderDetails.jsp");
    }
}