<%@ page import="com.jsp.entity.Student" %>
<%@ page import="java.util.List" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body>

<h2>Student Details</h2>

<table border="1">

    <tr>
        <th>Edit</th>
        <th>ID</th>
        <th>NAME</th>
        <th>AGE</th>
        <th>CLG</th>
        <th>DELETE</th>
    </tr>

<%
    List<Student> st = (List<Student>) request.getAttribute("s");

    if (st != null) {
        for (Student std : st) {
%>

    <tr>
        <td>
            <a href="<%=request.getContextPath()%>/edit/<%=std.getId()%>">
                Edit
            </a>
        </td>

        <td><%=std.getId()%></td>
        <td><%=std.getName()%></td>
        <td><%=std.getAge()%></td>
        <td><%=std.getClg()%></td>

        <td>
            <a href="<%=request.getContextPath()%>/delete/<%=std.getId()%>"
               onclick="return confirm('Are you sure you want to delete this student?');">
                Delete
            </a>
        </td>
    </tr>

<%
        }
    }
%>

</table>

</body>
</html>
