package com.servket;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/submitForm")
public class MyServlet extends HttpServlet{
	
	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		String myName = request.getParameter("name1");
		String myEmail = request.getParameter("email1");
		
//		Print Console
		System.out.println("Welcome :" +myName);
		System.out.println("Email :"+myEmail);
		
//		Print Browser
		PrintWriter out = response.getWriter();
		out.print("Welcome :" +myName);
		out.print("Email :"+myEmail);
	}
}
