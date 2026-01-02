<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header page</title>
</head>
<body>
<a href="all">HOME</a>
<sec:authorize access="hasRole('ADMIN')">
<a href="addPlayerForm">Add Player</a>
</sec:authorize>
<a href="logout" style="float:right">LOGOUT</a>
<h2></h2>
</body>
</html>