package com.rays.controller;

import java.io.IOException;
import java.util.List;

import com.rays.bean.MarksheetBean;
import com.rays.bean.UserBean;
import com.rays.model.MarksheetModel;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/MarkSheetListCtl.do")
public class MarkSheetListCtl extends HttpServlet {


	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		MarksheetModel model=new MarksheetModel();
		MarksheetBean bean=new MarksheetBean();
		
		int pageNo=1;
		int pageSize=5;
		
		List<MarksheetBean>list=model.search(bean, pageNo, pageSize);
		request.setAttribute("list", list);
		request.setAttribute("pageNo",pageNo);
		request.setAttribute("pageSize", pageSize);
		
		System.out.println("List Size=======>"+list.size());
		if(list.size()==0) {
			request.setAttribute("error","Record Not Found");
		}
		ServletUtility.forward("MarkSheetListView.jsp", request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		String op=request.getParameter("operation");
		System.out.println("op=="+op);
		
		MarksheetModel model=new MarksheetModel();
		MarksheetBean bean=new MarksheetBean();
		int pageNo=Integer.parseInt(request.getParameter("pageNo"));
		int pageSize=5;
		
		if(op.equals("previous")) {
			pageNo--;
		}
		
		if(op.equals("next")) {
			pageNo++;
		}
		if(op.equals("search")) {
			pageNo=1;
			bean.setRoll(Integer.parseInt(request.getParameter("roll")));
		}
		
		List<MarksheetBean>list=model.search(bean, pageNo, pageSize);
		request.setAttribute("list", list);
		request.setAttribute("pageNo",pageNo);
		request.setAttribute("pageSize",pageSize);
		System.out.println("List size ====>"+list.size());
		
		if(list.size()==0) {
			request.setAttribute("error", "Record not found");
		}
		ServletUtility.forward("MarkSheetListView.jsp", request, response);
	}


	}


