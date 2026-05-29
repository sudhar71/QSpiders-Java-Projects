<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
<%@ page import="com.app.entity.Todo" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>Your Todo List</h2>

<form action="addtodo" method="post">
    <input type="text" name="task" placeholder="Enter task"/>
    <input type="text" name="status" placeholder="Enter status"/>
    <button type="submit">Add</button>
</form>

<hr>
<%
    List<Todo> todos = (List<Todo>) request.getAttribute("todos");
%>

<h2>Your Todo List</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Task</th>
    <th>Date</th>
    <th>Status</th>
    <th>Action</th>
</tr>

<%
    if (todos != null) {
        for (Todo t : todos) {
%>
<tr>
    <td><%= t.getId() %></td>
    <td><%= t.getTask() %></td>
    <td><%= t.getDate() %></td>

    <!-- 🔄 UPDATE STATUS -->
    <td>
        <form action="updateStatus" method="post">
            <input type="hidden" name="id" value="<%= t.getId() %>"/>

            <select name="status">
                <option value="pending">Pending</option>
                <option value="ongoing">Ongoing</option>
                <option value="done">Done</option>
            </select>

            <button type="submit">Update</button>
        </form>
    </td>

    <td>
        <form action="deleteTodo" method="post">
            <input type="hidden" name="id" value="<%= t.getId() %>"/>
            <button type="submit">Delete</button>
        </form>
    </td>
</tr>
<%
        }
    }
%>
</table>
</body>
</html>