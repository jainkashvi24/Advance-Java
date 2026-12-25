<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Page</title>
</head>
<body>
	<%
	String success = (String) request.getAttribute("success");
	String error = (String) request.getAttribute("error");
	UserBean bean = (UserBean) request.getAttribute("bean");
	%>
	<%@ include file="Header.jsp"%>

	<div align="center">

		<h1><%=bean != null ? "Update User" : "Add User"%></h1>

		<h2 style="color: green"><%=success != null ? success : " "%>
		</h2>

		<h2 style="color: red"><%=error != null ? error : " "%>
		</h2>

		<form action="UserRegistrationCtl" method="post">
			<table>
				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="Enter Your First Name"></td>
				</tr>
				<tr>
					<th>Last Name</th>
					<td><input type="text" name="lastName" value=""
						placeholder="Enter your Last Name"></td>
				</tr>
				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="Enter your email id"></td>
				</tr>
				<tr>
					<th>Password</th>
					<td><input type="password" name="password" value=""
						placeholder="Enter your Password"></td>
				</tr>
				<tr>
					<th>Date Of Birth</th>
					<td><input type="date" name="dob" value=""></td>
				</tr>

				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="SignUp"></td>
				</tr>

			</table>
		</form>
	</div>
	<%@ include file="Footer.jsp"%>
</body>
</html>