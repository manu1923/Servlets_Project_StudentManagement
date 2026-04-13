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

@WebServlet("/changePassword")
public class ChangePassword extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String query="Update employee set password=? where id=?";
		String idI=req.getParameter("id");
		int id=Integer.parseInt(idI);
		String password=req.getParameter("password");
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee-management","postgres","mannuu123");
	        PreparedStatement preparedStatement=connection.prepareStatement(query);
	        preparedStatement.setString(1, password);
	        preparedStatement.setInt(2, id);
	        int rows=preparedStatement.executeUpdate();
	        if(rows!=0) {
	        	PrintWriter printWriter=resp.getWriter();
	        	printWriter.print("<h1>Password changed Login now</h1>");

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
