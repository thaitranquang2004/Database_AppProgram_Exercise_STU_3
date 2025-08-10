<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<a href="loaisach">Danh sach loai Sach</a></br>

	<form action="sach">
		
		Tua de:</br>
		<input type="text" name="tuade" /> </br>
		
		Gia:</br>
		<input type="number" name="gia" step="0.01" min="0" /> </br>
		
		Loai sach:</br>
		<select name="maloai" required>
        	<option value="">-- Chon loai sach --</option>
        	<c:forEach var="loaisach" items="${loaisachs}">
         		<option value="${loaisach.maloai}">${loaisach.tenloai}</option>
        	</c:forEach>
        </select>
		
		<input type="submit" name="action" value="Save" />
	
	</form>
	
	<h1>Danh sach sach</h1>
<table>
		<tr>
			<td>Ma sach</td>
			<td>Tua de</td>
			<td>Gia</td>
			<td>Ma Loai</td>
			<td>Delete</td>
			<td>Edit</td>
		</tr>
		<c:forEach items="${sachs}"  var="x">
			<tr>
				<td>${x.masach}</td>
				<td>${x.tuade}</td>
				<td>${x.gia}</td>
				<td>${x.ls.tenloai}</td>
				<td><a href="sach?action=del&id=${x.masach}">Delete</a></td>
				<td><a href="sach?action=edit&id=${x.masach}">Edit</a></td>
			</tr>
		</c:forEach>
	</table>

</body>
</html>