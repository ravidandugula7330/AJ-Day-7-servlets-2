package com.codegnan.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

/**
 * Servlet implementation class GerericServlet_01
 */
@WebServlet("/Generic")
public class GerericServlet_01 extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see GenericServlet#GenericServlet()
     */
    public GerericServlet_01() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#service(ServletRequest request, ServletResponse response)
	 */
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		response.setContentType("Text/html");
		PrintWriter out=response.getWriter();
		LocalTime time=LocalTime.now();
		int hour=time.getHour();
		String wishMessage="";
		if(hour<12) {
			wishMessage="Good Morning";
		}else {
			if(hour>=12&&hour<=17) {
				wishMessage="Good Afternoon";
			}else {
				wishMessage="Good Evening";
			}
		}
		out.println("<html>");
		out.println("<body>");
		out.println("<h1 style='color:aqua align='center'>");
		out.println("Hello Ravi" +wishMessage);
		out.println("</h1></body></html>");
		
	}

}
