<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="welcome" method="post">
    Enter Email: <input type="email" name="email"/>
    Enter Password:<input type="password" name="password"/>
    <button type="submit">Submit</button>
</form>
<h3 style="color:red">${error}</h3>
</body>
</html>