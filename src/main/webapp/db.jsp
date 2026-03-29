<%--
  Created by IntelliJ IDEA.
  User: reytan
  Date: 3/29/26
  Time: 9:04 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.io.PrintWriter" %>
<%@ page import="java.sql.*" %>
<%@ page errorPage="exception.jsp" %>
<html>
  <head>
    <title>Connect to Database using JSP</title>
  </head>
  <body>
   <%
    int id = 1;
    String url = "jdbc:postgresql://localhost:5432/school";
    String username = "reytan";
    String password = "Inspiron15";
    String output;
    PrintWriter pw = response.getWriter();
    Class.forName("org.postgresql.Driver");
    //Loads the postgresql driver into memory to talk to postgresql db

    Connection conn = DriverManager.getConnection(url,username,password);
    //DriverManager searches for drivers like org.postgresql.Driver to see which one understands the url and establishes a live connection if there is

    PreparedStatement ps = conn.prepareStatement("SELECT * FROM Teacher WHERE id = ?");
    ps.setInt(1,id);
    //1 is the index of the placeholder and replaces it with variable id

    ResultSet rs = ps.executeQuery();

    while(rs.next()){
        output = "Id: "+rs.getInt("id")+"<br>Name: "+rs.getString("name")+"<br>Course: "+rs.getString("course");
        pw.println(output);
    }
   %>
  </body>
</html>
