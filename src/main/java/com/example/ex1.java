package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ex1")
public class ex1 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1>je mappelle "+name+"et j’ai "+age+" ans</h1>");
    }
}
