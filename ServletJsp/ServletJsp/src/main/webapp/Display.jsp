
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="edu.jsp.entity.Movie"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


	<%
	List<Movie> li = (List<Movie>) request.getAttribute("List");
	%>
	<table border="1">
		<tr>
			<th>Name</th>
			<th>Actor</th>
			<th>Director</th>
			<th>Rating</th>
			<th>Price</th>
		</tr>

		<%
		for (Movie m : li) {
		%>

		<tr>
			<td><%=m.getName()%></td>
			<td><%=m.getActor()%></td>
			<td><%=m.getDirector()%></td>
			<td><%=m.getRating()%></td>
			<td><%=m.getTicketprice()%></td>
		</tr>

		<%
		}
		%>

	</table>

</body>
</html>