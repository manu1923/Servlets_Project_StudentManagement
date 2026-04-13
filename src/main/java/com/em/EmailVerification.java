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

@WebServlet("/verifyEmail")
public class EmailVerification extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String query="select id from employee where email=?";
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee-management","postgres","mannuu123");
	        PreparedStatement preparedStatement=connection.prepareStatement(query);
	        preparedStatement.setString(1, email);
	        ResultSet resultSet=preparedStatement.executeQuery();
	        if(resultSet.next()) {
	        	RequestDispatcher requestDispatcher=req.getRequestDispatcher("takeNewPassword.html");
	        	requestDispatcher.forward(req, resp);
	        }
	        else {
	        	PrintWriter printWriter=resp.getWriter();
	        	printWriter.print("<h1>Invalid Email or Register First</h1>");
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
