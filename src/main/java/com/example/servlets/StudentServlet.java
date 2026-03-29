package com.example.servlets;


import jakarta.servlet.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

import com.example.database.DbConnect;

public class StudentServlet implements Servlet {

    //it's the core class that all Servlets must implement, i.e core contract that all servlets must follow.
    //must implement methods such as init, getServletConfig, service, getServletInfo  and destroy

    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
//        Open database connections
//        Load configuration files
//        Initialize variables
    }
    @Override
    public ServletConfig getServletConfig(){
//       Returns the ServletConfig object that was passed to init().
//       Lets your servlet read configuration information from web.xml or annotations.
        return null;
    }
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

//        This is the core method that handles all requests to the servlet.
//        Every request (GET, POST, etc.) first goes here.

//        String name = servletRequest.getParameter("name");
//        String age = servletRequest.getParameter("age");
//        String content = "<div>Name: "+name+"<br>Age: "+age;

        String idParam = servletRequest.getParameter("id");
        PrintWriter out = servletResponse.getWriter();

        int id = 0;
        if (idParam != null) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                out.println("<h3>Invalid student ID</h3>");
                return;
            }
        } else {
            out.println("<h3>No student ID provided</h3>");
            return;
        }
        try (DbConnect db = new DbConnect()) {
            ResultSet rs = db.getStudent(id);

            if (rs.next()) {
                out.println("<h3>Student Info:</h3>");
                out.println("ID: " + rs.getInt("id") + "<br>");
                out.println("Name: " + rs.getString("name") + "<br>");
                out.println("Grade: " + rs.getString("grade") + "<br>");
            } else {
                out.println("<h3>No student found with ID " + id + "</h3>");
            }

        }
        catch(Exception e){
            e.printStackTrace(out);
        }

        servletResponse.setContentType("text/html");

    }
    @Override
    public String getServletInfo(){
//        Returns information about the servlet, like author, version, description.
        return "";
    }
    @Override
    public void destroy(){
//        Called once when the servlet is removed from memory, e.g., server shutdown or redeploy.
    }
}
