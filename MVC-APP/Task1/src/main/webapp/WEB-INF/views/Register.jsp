<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="registerdata" method="post">
    Enter Name: <input type="text" name="name"/><br>
    Enter Ph.Number:<input type="number" name="contact"/><br>
    Enter Email:<input type="email" name="email"/>
    Enter Password:<input type="password" name="password"/>
    Enter ConfirmPassword:<input type="password" name="confirmPassword"/>
    <button type="submit">Submit</button>
</form>
</body>
</html>