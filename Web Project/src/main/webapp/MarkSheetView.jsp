<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MarkSheet View</title>
</head>
<body>
<% 
String success = (String) request.getAttribute("success");
	String error = (String) request.getAttribute("error");
	%>
	<%@include file="Header.jsp"%>
	<div align="center">
	<h2>Add MarkSheet Data </h2>
	<h2 style="color: green"><%=success != null ? success : " "%>
		</h2>

		<h2 style="color: red"><%=error != null ? error : " "%>
		</h2>
		<form action="MarkSheetCtl.do" method="post">
			<table>
				<tr>
					<th>Roll No:</th>
					<td><input type="text" name="roll" value=""
						placeholder="Enter your Roll No"></td>
				</tr>

				<tr>
					<th>Name:</th>
					<td><input type="text" name="name" value=""
						placeholder="Enter your Name"></td>
				</tr>

				<tr>
					<th>Physics Marks</th>
					<td><input type="text" name="phy" value=""
						placeholder="Enter your Physics Marks"></td>
				</tr>

				<tr>
					<th>Chemistry Marks</th>
					<td><input type="text" name="chem" value=""
						placeholder="Enter your Chemistry Marks"></td>
				</tr>

				<tr>
					<th>Mathematics Marks</th>
					<td><input type="text" name="maths" value=""
						placeholder="Enter your Maths Marks"></td>
				</tr>
				<tr>
					<th>Login</th>
					<td><input type="email" name="login" value=""
						placeholder="Enter your Email id"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="Add"></td>
				</tr>

			</table>
		</form>

	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>