package com.rays.controller;

import java.io.IOException;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LoginCtl")
public class LoginCtl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String login = request.getParameter("login");
		String password = request.getParameter("password");

		System.out.println("Login : " + login + " Password : " + password);

		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		bean.setLogin(login);
		bean.setPassword(password);

		bean = model.authenticate(login, password);

		if (bean != null) {
			System.out.println("User Login successfully");
			request.setAttribute("success", "User Login successfully");
		} else {
			System.out.println("User Not Registered");
			request.setAttribute("error", "User Not Registered");
		}

		RequestDispatcher rd = request.getRequestDispatcher("LoginView.jsp");
		rd.forward(request, response);

	}

}
