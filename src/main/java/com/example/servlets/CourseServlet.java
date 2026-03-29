package com.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


//HTTPServlet is the concrete implementation of the servlet interface only designed for HTTP Requests
//@WebServlet(name="CourseServlet", value="/course")
public class CourseServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
        String courseId = req.getParameter("course_id");
        String name = req.getParameter("name");
        String content = "<div>Course: "+courseId+"<br> Name: "+name+"</div>";
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println(content);
    }
}
