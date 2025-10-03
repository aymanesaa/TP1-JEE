package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ex3")
public class ex3 extends HttpServlet{
    public void doGet(HttpServletRequest req, HttpServletResponse resp)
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
                "<span>requestURL : "+req.getRequestURL()+"</span><br />"+
                "<span>requestURI : "+req.getRequestURI()+"</span><br />"+
                "<span>contextPath : "+req.getContextPath()+"</span><br />"+
                "<span>servletPath : "+req.getServletPath()+"</span><br />"+
                "<span>queryString : "+req.getQueryString()+"</span><br />"+
                "<span>get Parameter text1 : "+req.getParameter("text1")+"</span><br />"+
                "<span>get Parameter text2 : "+req.getParameter("text2")+"</span><br /><br />"+
                "<h3>Server info</h3>"+
                "<span>serverName: "+req.getServerName()+"</span><br />"+
                "<span>serverPort: "+req.getServerPort()+"</span><br />"+
                "<h3>Client info</h3>"+
                "<span>remoteAddr : "+req.getRemoteAddr()+"</span><br />"+
                "<span>remoteHost : "+req.getRemoteHost()+"</span><br />"+
                "<span>remotePort : "+req.getRemotePort()+"</span><br />"+
                "<span>remoteUser : "+req.getRemoteUser()+"</span><br />"+
                "<h3>headers</h3>"+
                "<span>host : "+req.getHeader("host")+"</span><br />"+
                "<span>connection : "+req.getHeader("connection")+"</span><br />"+
                "<span>accept : "+req.getHeader("accept")+"</span><br />"+
                "<span>user-agent : "+req.getHeader("user-agent")+"</span><br />"+
                "<span>accept-encoding : "+req.getHeader("accept-encoding")+"</span><br />"+
                "<span>accept-language : "+req.getHeader("accept-language")+"</span><br />"+
                "<span>alexatoolbar-alx_ns_ph : "+req.getHeader("alexatoolbar-alx_ns_ph")+"</span><br />"+
                "<h3>Servlet Context Info </h3>"+
                "<span>realPath : "+req.getServletContext().getRealPath("/")+"</span><br />"+
                "</body>"+
                "</html>"
        );


    }
}
