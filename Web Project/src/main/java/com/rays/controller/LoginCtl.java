package com.rays.controller;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;
		String strongPasswordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";

		if (request.getParameter("login") == null || request.getParameter("login").equals("")) {
			request.setAttribute("login", "login is required");
			pass = false;
		} else if (!request.getParameter("login").endsWith("@gmail.com")) {
			request.setAttribute("login", "email is invalid format");
			pass = false;
		}

		if (request.getParameter("password") == null || request.getParameter("password").equals("")) {
			request.setAttribute("password", "password is required");
			pass = false;
		} else if (!request.getParameter("password").matches(strongPasswordRegex)) {
			request.setAttribute("password", "Strong password required");
			pass = false;
		}

		return pass;

	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in service method: " + request.getMethod());

		if (request.getMethod().equals("POST") && validate(request) == false) {
			ServletUtility.forward("LoginView.jsp", request, response);
			return;
		}

		super.service(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		System.out.println("in do get method");

		String op = request.getParameter("operation");
		System.out.println("op ====" + op);

		if (op != null) {
			HttpSession session = request.getSession();
			session.invalidate();
		}

		/*
		 * RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		 * rd.forward(request, response);
		 */
		ServletUtility.forward("LoginView.jsp", request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in dpo post method");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = request.getParameter("login");
		String password = request.getParameter("password");

		bean = model.authenticate(login, password);

		HttpSession session = request.getSession();

		System.out.println("Login : " + login + " Password : " + password);

		/*
		 * bean.setLogin(login); bean.setPassword(password);
		 * 
		 * bean = model.authenticate(login, password);
		 */

		if (bean != null) {
			/*
			 * System.out.println("User Login successfully");
			 * request.setAttribute("success", "User Login successfully");
			 */
			//RequestDispatcher rd = request.getRequestDispatcher("WelcomeCtl");
			/* rd.forward(request, response); */
			// request.setAttribute("user", bean);
			System.out.println("user login successfully");
//			request.setAttribute("user", bean);
			session.setAttribute("user", bean);
//			session.setMaxInactiveInterval(30);
//			RequestDispatcher rd = request.getRequestDispatcher("WelcomeView.jsp");
//			rd.forward(request, response);
			response.sendRedirect("WelcomeCtl");
			return;

		} else {
			System.out.println("User Not Registered or login password invalid");
			request.setAttribute("error", "User Not Registered");
		}

		/*
		 * RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		 * rd.forward(request, response);
		 */

		ServletUtility.forward("LoginView.jsp", request, response);

	}

}
