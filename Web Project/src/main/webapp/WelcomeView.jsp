<!DOCTYPE html>
<%@page
	import="org.apache.tomcat.util.http.parser.HttpHeaderParser.HeaderDataSource"%>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>
<body>
	<%@ include file="Header.jsp"%>
	<div align="center">
		<h1>Welcome to my Web Site <%=userBean !=null ? "(" + userBean.getFirstName()+")":""%></h1>
	</div>
	<%@ include file="Footer.jsp" %>
</body>
</html>