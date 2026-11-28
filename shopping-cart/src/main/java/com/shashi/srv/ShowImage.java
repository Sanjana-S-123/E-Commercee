package com.shashi.srv;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.shashi.service.ProductServiceImpl;

@WebServlet("/ShowImage")
public class ShowImage extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pid = req.getParameter("pid");
        byte[] img = pid != null ? new ProductServiceImpl().getProductImage(pid) : null;

        resp.setContentType("image/jpeg");
        try (OutputStream out = resp.getOutputStream()) {
            if (img != null && img.length > 0) {
                out.write(img);
            } else {
                try (InputStream fallback = getServletContext().getResourceAsStream("/images/noimage.jpg")) {
                    if (fallback != null) {
                        fallback.transferTo(out);
                    }
                }
            }
        }
    }
}