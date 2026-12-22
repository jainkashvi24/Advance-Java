package com.rays.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserRegistrationCtl")
public class UserRegistrationCtl extends HttpServlet {
	public boolean validate(HttpServletRequest request) {

		boolean pass = true;
		String strongPasswordRegex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$";
		String alphabetRegex = "^[A-Za-z]+$";

		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String login = request.getParameter("login");
		String password = request.getParameter("password");
		if (firstName == null || firstName.equals("")) {
			request.setAttribute("firstName", "login is required");
			pass = false;
		} else if (!firstName.matches(alphabetRegex)) {
			request.setAttribute("firstName", "Enter First Name in valid format");
			pass = false;
		}
		if (lastName == null || lastName.equals("")) {
			request.setAttribute("lastName", "Enter Last Name in valid format");
			pass = false;
		} else if (!lastName.matches("^[A-Za-z]+$")) {
			request.setAttribute("lastName", "Enter Last Name in valid format");
			pass = false;
		}

		if (login == null || login.equals("")) {
			request.setAttribute("login", "login is required");
			pass = false;
		} else if (!request.getParameter("login").endsWith("@gmail.com")) {
			request.setAttribute("login", "email is invalid format");
			pass = false;
		}

		if (request.getParameter("dob") == null || request.getParameter("dob").equals("")) {
			request.setAttribute("dob", "Date of Birth is required");
		}

		if (password == null || password.equals("")) {
			request.setAttribute("password", "password is required");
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

		if (request.getMethod().equals("POST") && validate(request) == false) {
			ServletUtility.forward("UserRegistration.jsp", request, response);
			return;
		}

		super.service(request, response);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		/*
		 * RequestDispatcher rd =
		 * request.getRequestDispatcher("UserRegistrationView.jsp"); rd.forward(request,
		 * response);
		 */
		ServletUtility.forward("UserRegistrationView.jsp", request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		UserBean bean = new UserBean();
		UserModel model = new UserModel();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		String firstN = request.getParameter("firstName");
		String lastN = request.getParameter("lastName");
		String login = request.getParameter("login");
		String password = request.getParameter("password");
		String dob = request.getParameter("dob");

		System.out.println("First Name : " + firstN + " Last Name : " + " Login : " + login + " Password : " + password
				+ " DOB : " + dob);

		try {
			bean.setFirstName(firstN);
			bean.setLastName(lastN);
			bean.setLogin(login);
			bean.setPassword(password);
			bean.setDob(sdf.parse(dob));

			model.add(bean);
			request.setAttribute("success", "User Register Successfully");
		} catch (Exception e) {
			request.setAttribute("error", e.getMessage());
			e.printStackTrace();
		}
		/*
		 * RequestDispatcher rd =
		 * request.getRequestDispatcher("UserRegistrationView.jsp"); rd.forward(request,
		 * response);
		 */
		ServletUtility.forward("UserRegistrationView.jsp", request, response);
	}

}
