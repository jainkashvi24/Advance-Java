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
	<%
	// UserBean bean=(UserBean)request.getAttribute("user");
	UserBean bean = (UserBean) session.getAttribute("user");
	%>
	<%
	if (bean != null) {
	%>
	<h2>
		Hii,
		<%=bean.getFirstName()%></h2>
	<div align="center">
		<a href="LoginCtl?operation=logout">Logout</a> | 
		<a href="#">Add User</a> |
		<a href="UserListCtl">User List</a> |
        <a href="MarkSheetCtl">ADD MarkSheet</a>
        <a href="MarkSheetListCtl">MarkSheet List</a>			
	</div>

	<%
	} else {
	%>
	<h2>Hii, Guest</h2>
	<div align="center">
		<a href="LoginCtl">Login</a> | <a href="UserRegistrationCtl">SignUp</a>
	</div>
	<%
	}
	%>

	<a href="WelcomeCtl">Home</a>
	<br>
	<hr>
</body>
</html>