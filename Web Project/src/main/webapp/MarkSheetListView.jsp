<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="com.rays.bean.MarksheetBean"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Iterator"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>MarkSheet List View</title>
</head>
<body>
	<%
	List<MarksheetBean> list = (List<MarksheetBean>) request.getAttribute("list");
	int pageNo = (int) request.getAttribute("pageNo");
	int pageSize = (int) request.getAttribute("pageSize");
	String error = (String) request.getAttribute("error");
	int index = ((pageNo - 1) * pageSize) + 1;
	Iterator<MarksheetBean> it = list.iterator();
	%>

	<%@include file="Header.jsp"%>
	<div align="center">
		<h2>MarkSheet List</h2>
		<h2 style="color: red">
			<%=error != null ? error : ""%>
		</h2>
		<form action="MarkSheetListCtl.do" method="post">
			<input type="hidden" name="pageNo" value="<%=pageNo%>">
			<table>
				<tr>
					<th>Roll No</th>
					<td><input type="text" name="roll" value=""
						placeholder="search by roll no"></td>
					<td><input type="submit" name="operation" value="search"></td>
				</tr>
			</table>

			<table border="2px" width="100%">

				<tr style="background: lightgreen;">
					<th>SNo.</th>
					<th>Roll No</th>
					<th>Name</th>
					<th>Physics</th>
					<th>Chemistry</th>
					<th>Maths</th>
					<th>Login</th>
				</tr>

				<%
				while (it.hasNext()) {
					MarksheetBean sheetBean = it.next();
				%>

				<tr align="center" style="background: yellow;">
					<td><%=index++%></td>
					<td><%=sheetBean.getRoll()%></td>
					<td><%=sheetBean.getName()%></td>
					<td><%=sheetBean.getPhysics()%></td>
					<td><%=sheetBean.getChemistry()%></td>
					<td><%=sheetBean.getMaths()%></td>
					<td><%=sheetBean.getLogin()%></td>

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
	<%@include file="Footer.jsp"%>
</body>
</html>