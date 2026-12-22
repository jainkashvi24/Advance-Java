<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lost view</title>
</head>
<body>
	<%
	String success = (String) request.getAttribute("success");
	String error = (String) request.getAttribute("error");
	%>
	<%@include file="Header.jsp"%>
	<div align="center">
		<h2>Lost Item</h2>
		<h2 style="color: green"><%=success != null ? success : ""%></h2>
		<h2 style="color: red"><%=error != null ? error : ""%></h2>
		<form action="LostCtl.do" method="post">
			<table>
				<tr>
					<th>Name</th>
					<td><input type="text" value="" name="name"
						placeholder="Enter Lost Item Name"></td>
				</tr>
				<tr>
					<th>Color</th>
					<td><input type="text" value="" name="color"
						placeholder="Enter Lost Item Color"></td>
				</tr>
				<tr>
					<th>Location</th>
					<td><input type="text" value="" name="location"
						placeholder="Enter Lost Item Location"></td>
				</tr>
				<tr>
					<th>Contact</th>
					<td><input type="text" value="" name="contact"
						placeholder="Enter your contact no"></td>
				</tr>
				<tr>
					<th></th>
					<td><input type="submit" name="operation" value="Add..."></td>
				</tr>

			</table>
		</form>
	</div>
	<%@include file="Footer.jsp"%>
</body>
</html>