package com.em;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/loginEmployee")
public class LoginEmployee extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("employee-email");
		String password=req.getParameter("employee-password");
		String query="select * from employee where email=? and password=?";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee-management","postgres","mannuu123");
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            ResultSet resultSet=preparedStatement.executeQuery();
            PrintWriter printWriter=resp.getWriter();
            if(resultSet.next()) {
            	printWriter.print("<h1>LOGIN SUCCESSFUL</h1>");
            	//validate based on role
            	//fetch role from rs obj
            	String role=resultSet.getString("role");
            	if(role.equals("manager")) {
            		//do manager operations
            		RequestDispatcher requestDispatcher=req.getRequestDispatcher("manager.html");
            		requestDispatcher.forward(req, resp);
            	}
            	else if(role.equals("developer")) {
            		//do developer operations
            		RequestDispatcher requestDispatcher=req.getRequestDispatcher("developer.html");
            		requestDispatcher.forward(req, resp);
            	}
            }
            else {
            	printWriter.print("<h1>INVALID EMAIL OR PASSWORD</h1>");
            	//display same login page
            	RequestDispatcher requestDispatcher=req.getRequestDispatcher("login.html");
            	requestDispatcher.include(req, resp);
            }
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}

}
