<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="https://jakarta.ee/taglibs/standard/core" prefix="c" %>
<html>
<head>
    <title>Réserver une Salle</title>
</head>
<body>
<h2>Réserver la salle : ${salle.nom}</h2>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/user/reservations" method="post">
    <input type="hidden" name="salleId" value="${salle.id}"/>
    
    Date et heure de début:
    <input type="datetime-local" name="dateDebut" required/><br/><br/>
    
    Date et heure de fin:
    <input type="datetime-local" name="dateFin" required/><br/><br/>
    
    <input type="submit" value="Réserver"/>
</form>

<a href="${pageContext.request.contextPath}/user/salles">Retour à la liste des salles</a>
</body>
</html>
