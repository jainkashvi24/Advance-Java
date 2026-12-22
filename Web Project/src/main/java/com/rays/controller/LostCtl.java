package com.rays.controller;

import java.io.IOException;

import com.rays.bean.LostBean;
import com.rays.model.LostModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LostCtl.do")
public class LostCtl extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		ServletUtility.forward("LostView.jsp", request, response);

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String color = request.getParameter("color");
		String location = request.getParameter("location");
		String contact = request.getParameter("contact");

		LostBean bean = new LostBean();
		LostModel model = new LostModel();

		try {
			bean.setName(name);
			bean.setColor(color);
			bean.setLocation(location);
			bean.setContact(contact);

			int id = model.add(bean);
			System.out.println(id);

			request.setAttribute("success", "Recored Added");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Exception in adding");
		}

		ServletUtility.forward("LostView.jsp", request, response);

	}

}
