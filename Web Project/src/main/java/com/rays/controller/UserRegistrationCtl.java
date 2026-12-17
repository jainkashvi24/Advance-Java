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
