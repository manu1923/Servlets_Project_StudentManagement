<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<% String option=request.getParameter("update-option");
   session.setAttribute("option", option);
   if(option.equals("NAME")){
%>
<form action="update">
   ENTER ID : <input type="text" name="developer-id"><br>
   ENTER NEW NAME : <input type="text" name="developer-name"><br>
   <input type="submit" value="UPDATE">
   <%}
   else if(option.equals("EMAIL")){
   %>
   <form action="update">
   ENTER ID : <input type="text" name="developer-id"><br>
   ENTER NEW EMAIL : <input type="text" name="developer-email"><br>
   <input type="submit" value="UPDATE">
   <%}
   else if(option.equals("PHONENUMBER")){
   %>
   <form action="update">
   ENTER ID : <input type="text" name="developer-id"><br>
   ENTER NEW PHONENUMBER : <input type="text" name="developer-phonenumber"><br>
   <input type="submit" value="UPDATE">
   <%} %>
</form>
</body>
</html>