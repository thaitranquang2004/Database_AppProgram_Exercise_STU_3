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

	<form action="sach">
	
		Tua de:</br>
		<input type="text" name = "tuade" value="${sachOld.tuade }"/> </br>
		
		Gia:</br>
		<input type="number" name="gia" step="0.01" min="0" value="${sachOld.gia }" /> </br>
		
		Loai sach:</br>
		<select name="maloai" required>
        	<option value="${sachOld.ls.maloai }">${sachOld.ls.tenloai }</option>
        	<c:forEach var="loaisach" items="${loaisachs}">
         		<option value="${loaisach.maloai}">${loaisach.tenloai}</option>
        	</c:forEach>
        </select>
		
		<input type="hidden" name = "id" value="${sachOld.masach }"/> </br>
		
		<input type="submit" name="action" value="Update" />
	
	</form>
	
</body>
</html>