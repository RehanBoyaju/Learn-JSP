package com.example.servlets;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.io.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.PrintWriter;

//Provides default implementations for all Servlet methods except service()
//Protocol-independent → it does not know HTTP (GET, POST, etc.)
@WebServlet(name="TeacherServlet", value="/teacher")
public class TeacherServlet extends GenericServlet {
    @Override
    public void service(ServletRequest request, ServletResponse response) throws ServletException,IOException{

        String name = request.getParameter("name");
        String course = request.getParameter("course");
        String content = "<div>Name: "+name+"<br>Course: "+course;

        response.setContentType("text/html");
        var out = response.getWriter(); //throws IOException bcs writing to http response can cause errors
        out.println(content);

    }
}
