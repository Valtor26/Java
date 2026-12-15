<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP Web App</title>
</head>
<body>
	<h1>JSP Web Application</h1>
	
	<%-- import statements --%> 
	<%@ page import="java.util.Date"
	
	%>
	
	<%-- declaration tag --%>
	<%!
		int age=18;
	%>
	
	
	<%-- scriplet tag: converted to servlet by jsp  --%>
	<%
		String name = request.getParameter("uname");
		String city = request.getParameter("ucity");
		
		Date date = new Date();
		out.println("Hello " + name);
		
	%>
	
	<%-- expression tag: to print --%>
	<h1><%= date %></h1>
	<h2><%= city %></h2>
</body>
</html>