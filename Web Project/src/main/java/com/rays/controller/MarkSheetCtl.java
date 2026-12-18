package com.rays.controller;

import java.io.IOException;

import com.rays.bean.MarksheetBean;
import com.rays.model.MarksheetModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MarkSheetCtl.do")
public class MarkSheetCtl extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		ServletUtility.forward("MarkSheetView.jsp", request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		
		
		int roll = Integer.parseInt(request.getParameter("roll"));
		String name = request.getParameter("name");
		int phy = Integer.parseInt(request.getParameter("phy"));
		int chem = Integer.parseInt(request.getParameter("chem"));
		int maths = Integer.parseInt(request.getParameter("maths"));
		String login = request.getParameter("login");

		MarksheetBean bean = new MarksheetBean();
		MarksheetModel model = new MarksheetModel();

		try {
		bean.setRoll(roll);
		bean.setName(name);
		bean.setPhysics(phy);
		bean.setChemistry(chem);
		bean.setMaths(maths);
		bean.setLogin(login);
		
		model.add(bean);
		System.out.println("Recored Inserted");

		request.setAttribute("success","Record Inserted");
		}
		catch(Exception e) {
			e.printStackTrace();
		request.setAttribute("error",e.getMessage());
	}
		ServletUtility.forward("MarkSheetView.jsp", request, response);
	}

}
