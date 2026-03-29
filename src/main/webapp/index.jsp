<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import = "java.io.PrintWriter" %>
<!-- This line is called a jsp directive which gives instructions to jsp container before the page is compiled into a servlet. -->
<!-- It gives directives related to page settings, can also include another file with include or  taglib for custom tags -->

<!DOCTYPE html>
<html>
<head>
  <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hello World!" %></h1>
<br/>
<a href="hello-servlet">Hello Servlet</a>
<%
int i;
PrintWriter pw = response.getWriter();
for(i=0;i<5;i++){
    pw.println(i);
}
%>
</body>
</html>