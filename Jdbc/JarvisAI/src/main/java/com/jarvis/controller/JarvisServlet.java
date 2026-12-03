
package com.jarvis.controller;

import java.io.IOException;

import com.jarvis.service.JarvisService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/jarvis")
public class JarvisServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html;charset=UTF-8");

		response.getWriter().println("<h1>Hello! I am JARVIS.</h1>");

		response.getWriter().println("<p>Your Java AI Assistant is running.</p>");
	}

@Override
protected void doPost(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String command = request.getParameter("command");

    JarvisService service = new JarvisService();

    String answer = service.processCommand(command);

    response.setContentType("text/html;charset=UTF-8");

    response.getWriter().println("<h1>JARVIS</h1>");

    response.getWriter().println(
            "<p>Your Command: " + command + "</p>");

    response.getWriter().println(
            "<h3>" + answer + "</h3>");
}

}
