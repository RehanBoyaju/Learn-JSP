<%--
  Created by IntelliJ IDEA.
  User: reytan
  Date: 3/28/26
  Time: 3:24 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Title</title>
  </head>
  <body>
    <form action="/Servlets_war_exploded/student">
        <input type="text" name="name" placeholder="name">
        <input type="number" name="age" placeholder="age">
        <input type="submit" value="Submit">
    </form>
    <form action="/Servlets_war_exploded/teacher">
        <input type="text" placeholder="name" name="name">
        <input type="text" placeholder="course" name="course">
        <input type="submit" value="Submit">
    </form>
    <form action="/Servlets_war_exploded/course">
         <input type="text" placeholder="name" name="course_id">
         <input type="text" placeholder="course" name="course">
         <input type="submit" value="Submit">
    </form>
  </body>
</html>
