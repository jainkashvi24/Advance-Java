package com.rays.controller;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ForgetCtl")
public class ForgetCtl extends HttpServlet {

	public boolean validate(HttpServletRequest request) {

		boolean pass = true;
		String login = request.getParameter("login");

		if (login == null || login.equals("")) {
			request.setAttribute("login", "Login is required");
			pass = false;
		} else if (!request.getParameter("login").endsWith("@gmail.com")) {
			request.setAttribute("login", "Email is invalid format");
			pass = false;
		}

		return pass;
	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		if (request.getMethod().equalsIgnoreCase("post") && validate(request) == (false)) {
			ServletUtility.forward("ForgetView.jsp", request, response);
		}
		super.service(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		/*
		 * RequestDispatcher rd = request.getRequestDispatcher("ForgetView.jsp");
		 * rd.forward(request, response);
		 */
		ServletUtility.forward("ForgetView.jsp", request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		String login = request.getParameter("login");
		bean = model.forgetPassword(login);

		if (bean != null) {
			request.setAttribute("password", bean.getPassword());
		} else {
			request.setAttribute("errorMsg", "User not found");
		}

		ServletUtility.forward("ForgetView.jsp", request, response);

	}

}
