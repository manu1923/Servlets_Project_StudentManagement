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

@WebServlet("/addDeveloper")
public class AddDeveloper extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String id=req.getParameter("developer-id");
		String name=req.getParameter("developer-name");
		String email=req.getParameter("developer-email");
		String password=req.getParameter("developer-password");
		String phonenumber=req.getParameter("developer-phonenumber");
		String salary=req.getParameter("developer-salary");
		
		//conversion-Parsing
		int idInt=Integer.parseInt(id);
		int phonenumberInt=Integer.parseInt(phonenumber);
		double salaryDouble=Double.parseDouble(salary);
		
		//inserting all data to table --jdbc 5 steps
		
				try {
					Class.forName("org.postgresql.Driver");
					Connection connection=DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee-management","postgres","mannuu123");
					String query="Insert into employee values(?,?,?,?,?,?,?)";
					PreparedStatement preparedStatement=connection.prepareStatement(query);
					preparedStatement.setInt(1, idInt);
					preparedStatement.setString(2, name);
					preparedStatement.setString(3, email);
					preparedStatement.setString(4, password);
					preparedStatement.setInt(5, phonenumberInt);
					preparedStatement.setDouble(6, salaryDouble);
					preparedStatement.setString(7, "developer");
					int rows=preparedStatement.executeUpdate();
					
					PrintWriter printWriter=resp.getWriter();
					if(rows!=0) {
						printWriter.print("<h1>Developer Added Successfully</h1>");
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
