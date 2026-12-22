<%@page import="java.util.Iterator"%>
<%@page import="java.util.List"%>
<%@page import="com.rays.bean.UserBean"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
</head>
<body>
	<%
	List<UserBean> list = (List<UserBean>) request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	String error = (String) request.getAttribute("error");
	int index = ((pageNo - 1) * pageSize) + 1;
	Iterator<UserBean> it = list.iterator();
	%>
	<%@ include file="Header.jsp"%>
	<div align="center">
		<h1>User List</h1>
		<h2 style="color: red">
			<%=error != null ? error : ""%>
		</h2>
		<form action="UserListCtl.do" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table>
				<tr>
					<th>First Name</th>
					<td><input type="text" name="firstName" value=""
						placeholder="search by firstName"></td>
					<td><input type="submit" name="operation" value="search"></td>
				</tr>
			</table>

			<table border="2px" width="100%">

				<tr style="background: lightgreen;">
					<th>Delete</th>
					<th>SNo.</th>
					<th>First Name</th>
					<th>Last Name</th>
					<th>Login</th>
					<th>DOB</th>
					<th>Edit</th>
				</tr>

				<%
				while (it.hasNext()) {
					UserBean userBean = it.next();
				%>

				<tr align="center" style="background: yellow;">
				<td><input type="checkbox" value="<%=bean.getId() %>" name="ids"></td>
					<td><%=index++%></td>
					<td><%=userBean.getFirstName()%></td>
					<td><%=userBean.getLastName()%></td>
					<td><%=userBean.getLogin()%></td>
					<td><%=userBean.getDob()%></td>
					<td><a href="AddUserCtl.do">Edit</a></td>
				</tr>
				<%
				}
				%>

			</table>

			<table width="100%">

				<tr>
					<td><input type="submit" name="operation"
						<%=pageNo == 1 ? "disabled" : ""%> value="previous"></td>
					<td align="center"><input type="submit" name="operation"
						value="delete" disabled></td>
					<td align="right"><input type="submit" name="operation"
						value="next" <%=list.size() < pageSize ? "disabled" : ""%>></td>
				</tr>

			</table>

		</form>

	</div>

	<%@ include file="Footer.jsp"%>
</body>
</html>