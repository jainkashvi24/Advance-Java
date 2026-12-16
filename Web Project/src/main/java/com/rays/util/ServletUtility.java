package com.rays.util;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletUtility {
	
	public static void forward(String Page,HttpServletRequest request,HttpServletResponse response) {
		RequestDispatcher rd=request.getRequestDispatcher(Page);
		try {
			rd.forward(request,response);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
