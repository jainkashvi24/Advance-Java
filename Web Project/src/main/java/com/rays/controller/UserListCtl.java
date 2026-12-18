package com.rays.controller;

import java.io.IOException;
import java.util.List;

import com.rays.bean.UserBean;
import com.rays.model.UserModel;
import com.rays.util.ServletUtility;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UserListCtl.do")
public class UserListCtl extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("in do get method");
		
		UserModel model=new UserModel();
		UserBean bean=new UserBean();
		int pageNo=1;
		int pageSize=5;
		
		List<UserBean> list=model.search(bean, pageNo, pageSize);
		request.setAttribute("list",list);
		request.setAttribute("pageNo", pageNo);
		request.setAttribute("pageSize", pageSize);
		System.out.println("List size=====>"+list.size());
		if(list.size()==0) {
			request.setAttribute("error", "Record not found");
		}
		
		ServletUtility.forward("UserListView.jsp", request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String op=request.getParameter("operation");
		System.out.println("op=="+op);
		
		UserModel model=new UserModel();
		UserBean bean=new UserBean();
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
			bean.setFirstName(request.getParameter("firstName"));
		}
		
		List<UserBean>list=model.search(bean, pageNo, pageSize);
		request.setAttribute("list", list);
		request.setAttribute("pageNo",pageNo);
		request.setAttribute("pageSize",pageSize);
		System.out.println("List size ====>"+list.size());
		
		if(list.size()==0) {
			request.setAttribute("error", "Record not found");
		}
		ServletUtility.forward("UserListView.jsp", request, response);
	}

}
