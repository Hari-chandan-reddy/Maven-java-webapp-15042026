package com.codegnan.javawebapp15092026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUpServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		
		int employeeId = Integer.parseInt(req.getParameter("empid"));
		String firstName = req.getParameter("fname");
		String lastName = req.getParameter("lname");
		String gender = req.getParameter("gen");
		String[] qualifications = req.getParameterValues("qual");
		String dateOfJoining = req.getParameter("doj");
		String country = req.getParameter("ctr");
		String emailAddress = req.getParameter("emadd");
		String loginPassword = req.getParameter("pass");

		out.println("Employee ID: "+ employeeId);
		out.println("<br>First Name: "+ firstName);
		out.println("<br>Last Name: "+lastName);
		out.println("<br>Gender: "+ gender);
		
		if (qualifications != null)
			for (String q : qualifications)
				out.println("<br>Qualification: "+ q);

		out.println("<br>Country of Birth: "+ country);
		out.println("<br>Date of Joining: "+ dateOfJoining);
		out.println("<br>Email Address: "+ emailAddress);
		out.println("<br>Password: "+ loginPassword);
		
		
		/*
		out.println("Employee Id: " + Integer.parseInt(req.getParameter("empid")) + "<br>");
		out.println("First Name: " + req.getParameter("fname") + "<br>");
		out.println("Last Name: " + req.getParameter("lname") + "<br>");
		out.println("Date Of Joining: " + req.getParameter("doj") + "<br>");
		out.println("Gender: " + req.getParameter("gen") + "<br>");
		
		for(String q: req.getParameterValues("emadd")) {
			out.println("Email Address: " +  + "<br>");
		}
		out.println("Email Address: " + req.getParameter("emadd") + "<br>");
		out.println("Password: " + req.getParameter("pass"));
		*/
	}
}