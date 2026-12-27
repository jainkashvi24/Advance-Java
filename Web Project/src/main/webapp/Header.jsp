<%@page import="com.rays.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header</title>
</head>
<body>
	<div align="center">
		<%
		// UserBean bean=(UserBean)request.getAttribute("user");
		UserBean userBean = (UserBean) session.getAttribute("user");
		%>
		<%
		if (userBean != null) {
		%>
		<h2>
			Hey,
			<%=userBean.getFirstName()%></h2>
		<a href="LoginCtl?operation=logout">Logout</a> | <a href="UserViewCtl.do">Add
			User</a> | <a href="UserListCtl.do">User List</a> | <a
			href="MarkSheetCtl.do">ADD MarkSheet</a> | <a
			href="MarkSheetListCtl.do">MarkSheet List</a> | <a href="LostCtl.do">Add
			Lost Item</a>| <a href="LostListCtl.do">Lost List</a>

		<%
		} else {
		%>
		<h2>Hey,Guest</h2>
		<a href="LoginCtl">Login</a> | <a href="UserRegistrationCtl">SignUp</a>
		|
		<%
		}
		%>

		<a href="WelcomeCtl">Home</a> <br>
		<hr>
	</div>
</body>
</html>