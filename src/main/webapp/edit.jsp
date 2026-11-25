<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
</head>
<body>

<h2>Edit Student Details</h2>

<form action="${pageContext.request.contextPath}/update" method="post">

<input type="hidden" name="id" value="${std.getId()}"><br><br>
<input type="text" name="name" value="${std.getName()}"><br><br>
<input type="number" name="age" value="${std.getAge()}"><br><br>
<input type="text" name="clg" value="${std.getClg()}"><br><br>
 <input type="submit">

</form>

</body>
</html>