package com.em;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/update")
public class UpdateDeveloper extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session= req.getSession();
		String option=(String) session.getAttribute("option");
		
		int id=Integer.parseInt(req.getParameter("developer-id"));
		String name=req.getParameter("developer-name");
		String email=req.getParameter("developer-email");
	
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee-management","postgres","mannuu123");
			PreparedStatement preparedStatement=null;
			if(option.equals("NAME")) {
				String query="update employee set name=? where id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setString(1, name);
				preparedStatement.setInt(2, id);
				
			}
			else if(option.equals("EMAIL")) {
				String query="update employee set email=? where id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setString(1, email);
				preparedStatement.setInt(2, id);
				
			}
			else if(option.equals("PHONENUMBER")) {
				int phone=Integer.parseInt(req.getParameter("developer-phonenumber"));
				String query="update employee set phonenumber=? where id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setInt(1, phone);
				preparedStatement.setInt(2, id);
				
			}
			
			int row=preparedStatement.executeUpdate();
			PrintWriter printWriter=resp.getWriter();
			if(row!=0) {
				printWriter.print("<h1>Updated Successfully</h1>");
			}
			
			connection.close();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
