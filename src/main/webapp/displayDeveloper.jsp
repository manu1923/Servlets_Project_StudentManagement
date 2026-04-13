<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


<table border=0>
 <tr>
 <th>ID</th>
 <th>NAME</th>
 <th>EMAIL</th>
 <th>ROLE</th>
 <th>PHONENUMBER</th>
 <th>SALARY</th>
 </tr>
  <%
 
 ResultSet resultSet=(ResultSet)request.getAttribute("data");
 while(resultSet.next()){
 int id=(Integer)resultSet.getInt("id");
String name = resultSet.getString("name");
 String email = resultSet.getString("email");
 String role = resultSet.getString("role");
 double salary = resultSet.getDouble("salary");
 int phone = resultSet.getInt("phonenumber");
 
 
%>
<tr>
  <td><%= id %></td>
  <td><%= name %></td>
  <td><%= email %></td>
  <td><%= role %></td>
  <td><%= phone %></td>
  <td><%= salary %></td>
  
</tr>
<%} %>
</table>
</body>
</html>