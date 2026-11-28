package com.shashi.srv;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.shashi.service.CartServiceImpl;

@WebServlet("/AddtoCart")
public class AddtoCart extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String userEmail = session != null ? (String) session.getAttribute("username") : null;
        if (userEmail == null) {
            resp.sendRedirect("login.jsp?message=Please login to add items to your cart.");
            return;
        }
        String prodId = req.getParameter("pid");
        int qty = 1;
        try {
            if (req.getParameter("qty") != null) {
                qty = Integer.parseInt(req.getParameter("qty"));
            }
        } catch (NumberFormatException ignored) {}

        String status = new CartServiceImpl().addToCart(userEmail, prodId, qty);
        session.setAttribute("cartMessage", status);
        resp.sendRedirect("userHome.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}