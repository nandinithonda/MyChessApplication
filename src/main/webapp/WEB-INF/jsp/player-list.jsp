<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"  %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>list of players</title>

</head>
<body>
<%@ include file="header.jsp" %>
<h1> Welcome to player home! </h1>
<h2>Welcome <sec:authentication property="principal.username"/></h2>
<h2>Permission <sec:authentication property="principal.authorities"/></h2>
<h3> List of players</h3>
<table border="1">
<thead>
<tr>
<th>ID</th>
<th>PlayerName</th>
<th>Status(whether ready or not ready to play)</th>

</tr>
</thead>
<tbody>
<c:forEach var="player" items="${players}">
<tr>
<td><c:out value="${player.playerId}"></c:out></td>
<td><c:out value="${player.playerName}"></c:out></td>
<td><c:out value="${player.status}"></c:out></td>
<sec:authorize access="hasRole('ADMIN')">
<td><a href="updatePlayerForm?playerId=<c:out value="${player.playerId}"></c:out>">update</a></td>
<td><a href="deletePlayer?playerId=<c:out value="${player.playerId}"></c:out>">delete</a></td>
</sec:authorize>
</tr>
</c:forEach>
</tbody>
</table>
</body>
</html>

