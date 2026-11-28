package com.shashi.srv;

import java.io.IOException;
import java.io.InputStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import com.shashi.beans.ProductBean;
import com.shashi.service.ProductServiceImpl;

@WebServlet("/UpdateProductSrv")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024)
public class UpdateProductSrv extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid = req.getParameter("pid");
        String name = req.getParameter("name");
        String type = req.getParameter("type");
        String info = req.getParameter("info");
        double price = Double.parseDouble(req.getParameter("price"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        byte[] imageBytes = null;
        Part imagePart = req.getPart("image");
        if (imagePart != null && imagePart.getSize() > 0) {
            try (InputStream is = imagePart.getInputStream()) {
                imageBytes = is.readAllBytes();
            }
        }

        ProductBean product = new ProductBean(pid, name, type, info, price, quantity, imageBytes);
        String status = new ProductServiceImpl().updateProduct(product);
        req.setAttribute("message", status);
        req.getRequestDispatcher("updateProduct.jsp?pid=" + pid).forward(req, resp);
    }
}