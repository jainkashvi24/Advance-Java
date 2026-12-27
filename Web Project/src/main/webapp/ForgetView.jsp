<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forget Password View</title>
</head>
<body>
	<%@ include file="Header.jsp"%>

	<%
	String password = (String) request.getAttribute("password");
	String error = (String) request.getAttribute("errorMsg");
	%>

	<div align="center">
		<h1>Forget Password</h1>
		
		<h2 style="color: green"><%=password != null ? password : ""%></h2>
		<h2 style="color: red"><%=error != null ? error : ""%></h2>
		
		<form action="ForgetCtl" method="post">
			<table>
				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="Enter your email"></td>
					<td style="color: red"><%=request.getAttribute("login") != null ? request.getAttribute("login") : ""%></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="Goooo"></td>
				</tr>
			</table>
		</form>
	</div>

	<%@ include file="Footer.jsp"%>

</body>
</html>