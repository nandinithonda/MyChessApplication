<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>save player</title>
</head>
<body>
<%@ include file="header.jsp" %>
<c:if test="${player==null}">
<h1> Add new player</h1>
<form action="addPlayer" method="post">
</c:if>
<c:if test="${player!=null}">
<h1> Update a player</h1>
<form action="updatePlayer" method="post">
</c:if>
<input type="hidden" name="playerId" value='<c:out value="${player.playerId}"></c:out>'/>
PlayerName:  <input type="text" name="playerName" size="32" value='<c:out value="${player.playerName}"></c:out>' required/>
<br>
<label>Status:</label>
<input type="radio" id="ready" name="status" value="Ready" 
    <c:if test="${player.status == 'Ready'}">checked</c:if> />
<label for="ready">Ready</label>

<input type="radio" id="notReady" name="status" value="Not Ready" 
    <c:if test="${player.status == 'Not Ready'}">checked</c:if> />
<label for="notReady">Not Ready</label>

<br>
<c:if test="${player==null}"> 
<input type="submit" value="Add" />
</c:if>
<c:if test="${player!=null}">
<input type="submit" value="Update" />
</c:if>

</form>
<h3>
<%= request.getAttribute("message")==null?"":request.getAttribute("message") %>
</h3>

</body>
</html>