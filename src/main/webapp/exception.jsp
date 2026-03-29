<%--
  Created by IntelliJ IDEA.
  User: reytan
  Date: 3/29/26
  Time: 9:12 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isErrorPage="true" %>
<html>
  <head>
    <title>Error Page</title>
  </head>
  <body>
    <h2>Something went wrong</h2>
    <%
        out.print(exception.getMessage());
    %>
    <%= exception.getMessage() %>
  </body>
</html>
