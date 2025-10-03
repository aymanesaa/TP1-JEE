package com.example;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/formulaire")
public class form extends HttpServlet{
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>"+
                "<html lang=\"en\">"+
                "<head>"+
                "<meta charset=\"UTF-8\">"+
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">"+
                "<title>Document</title>"+
                "</head>"+
                "<body>"+
                "<p>UserName : "+req.getParameter("UserName")+"</p>\n"+
                "<p>Password : "+req.getParameter("Password")+"</p>\n"+
                "<p>FirstName : "+req.getParameter("FirstName")+"</p>\n"+
                "<p>LastName : "+req.getParameter("LastName")+"</p>\n"+
                "<p>Gender : "+req.getParameter("Gender")+"</p>\n"+
                "<p>Address : "+req.getParameter("Address")+"</p>\n"+
                "</body>"+
                "</html>"
                );
    }
}
