package com.shashi.srv;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.shashi.service.UserServiceImpl;

@WebServlet("/LoginSrv")
public class LoginSrv extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String userName = req.getParameter("username");
        String password = req.getParameter("password");
        String userType = req.getParameter("usertype");

        HttpSession session = req.getSession();
        if ("admin".equals(userType)) {
            if ("admin@gmail.com".equals(userName) && "admin".equals(password)) {
                session.setAttribute("username", userName);
                session.setAttribute("password", password);
                session.setAttribute("usertype", "admin");
                resp.sendRedirect("adminViewProduct.jsp");
            } else {
                req.setAttribute("message", "Invalid Admin Credentials!");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        } else {
            String status = new UserServiceImpl().isValidCredential(userName, password);
            if ("valid".equals(status)) {
                session.setAttribute("username", userName);
                session.setAttribute("password", password);
                session.setAttribute("usertype", "customer");
                resp.sendRedirect("userHome.jsp");
            } else {
                req.setAttribute("message", status);
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect("login.jsp");
    }
}