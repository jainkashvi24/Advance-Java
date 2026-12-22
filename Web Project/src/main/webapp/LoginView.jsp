<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>
	<%
	String success = (String) request.getAttribute("success");
	String error = (String) request.getAttribute("error");
	%>

	<%@ include file="Header.jsp"%>
	<div align="center">
		<h1>Login Page</h1>

		<h2 style="color: green"><%=success != null ? success : " "%>
		</h2>

		<h2 style="color: red"><%=error != null ? error : " "%>
		</h2>

		<form action="LoginCtl" method="post">
			<table>
				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="Enter your email"></td>
						<td style="color: red"><%=request.getAttribute("login") != null ? request.getAttribute("login") : ""%></td>
				</tr>
				<tr>
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="Enter your Password"></td>
						<td style="color: red"><%=request.getAttribute("password") != null ? request.getAttribute("password") : ""%></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="Login"></td>
				</tr>
							</table>
		</form>
		 <a href="ForgetCtl">Forget Password</a>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>