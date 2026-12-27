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

@WebServlet("/UserViewCtl.do")
public class UserViewCtl extends HttpServlet {
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;
		String strongPasswordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
		String alphabetRegex = "^[A-Za-z]+$";

		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String login = request.getParameter("login");
		String password = request.getParameter("password");

		if (firstName == null || firstName.equals("")) {
			request.setAttribute("firstName", "First Name is required");
			pass = false;
		} else if (!firstName.matches(alphabetRegex)) {
			request.setAttribute("firstName", "Enter First Name in valid format");
			pass = false;
		}
		if (lastName == null || lastName.equals("")) {
			request.setAttribute("lastName", "Last Name in required");
			pass = false;
		} else if (!lastName.matches("^[A-Za-z]+$")) {
			request.setAttribute("lastName", "Enter Last Name in valid format");
			pass = false;
		}

		if (login == null || login.equals("")) {
			request.setAttribute("login", "Login is required");
			pass = false;
		} else if (!request.getParameter("login").endsWith("@gmail.com")) {
			request.setAttribute("login", "Email is invalid format");
			pass = false;
		}

		if (request.getParameter("dob") == null || request.getParameter("dob").equals("")) {
			request.setAttribute("dob", "Date of Birth is required");
			pass = false;
		}

		if (password == null || password.equals("")) {
			request.setAttribute("password", "Password is required");
			pass = false;
		} else if (!request.getParameter("password").matches(strongPasswordRegex))

		{
			request.setAttribute("password", "Strong password required");
			pass = false;
		}

		return pass;

	}

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		System.out.println("in service method: " + request.getMethod());

		if (request.getMethod().equalsIgnoreCase("POST") && validate(request) == false) {
			ServletUtility.forward("UserView.jsp", request, response);
			return;
		}

		super.service(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserBean bean = new UserBean();
		UserModel model = new UserModel();

		String id = request.getParameter("id");

		if (id != null) {
			bean = model.findByPk(Integer.parseInt(id));
			request.setAttribute("bean", bean);
		}

		ServletUtility.forward("UserView.jsp", request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

}
