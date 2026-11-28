package com.shashi.srv;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.shashi.service.OrderServiceImpl;

@WebServlet("/ShipmentServlet")
public class ShipmentServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String orderId = req.getParameter("orderId");
        String status = new OrderServiceImpl().shipOrder(orderId);
        req.getSession().setAttribute("shipMessage", status);
        resp.sendRedirect("unshippedItems.jsp");
    }
}