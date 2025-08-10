<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
    <%
    	if (session.getAttribute("visited") == null) {
        	session.setAttribute("visited", true);
        	response.sendRedirect("loaisach");
        	return;
    	}
	%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<a href="sach">Danh sach Sach</a></br>

	<form action="loaisach">
	
		Ten loai:</br>
		<input type="text" name = "tenloai"/> </br>
		<input type="submit" name="action" value="Save" />
	
	</form>
	
	<h1>Danh sach loai sach</h1>
	
	<table>
		<tr>
			<td>Ma loai</td>
			<td>Ten loai</td>
			<td>Delete</td>
			<td>Edit</td>
		</tr>
		
		<c:forEach items="${loaisachs}"  var="x">
		
			<tr>
			
				<td>${x.maloai}</td>
				<td>${x.tenloai}</td>
				<td><a href="loaisach?action=del&id=${x.maloai}">Delete</a></td>
				<td><a href="loaisach?action=edit&id=${x.maloai}">Edit</a></td>
			
			</tr>
		
		</c:forEach>
	</table>

</body>
</html>