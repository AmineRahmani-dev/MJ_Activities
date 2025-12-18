<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="https://jakarta.ee/taglibs/standard/core" prefix="c" %>
<%@ page import="java.util.List"%>
<%@ page import="com.maisonjeunes.model.Salle"%>
<%@ page import="com.maisonjeunes.model.Reservation"%>

<html>
<head>
    <title>Liste des Salles - Utilisateur</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<h2>Liste des salles disponibles</h2>

<!-- Formulaire de filtrage -->
<form method="get" action="${pageContext.request.contextPath}/user/salles">
    Type: <input type="text" name="type" value="${param.type}"/>
    Equipement: <input type="text" name="equipement" value="${param.equipement}"/>
    Capacité minimum: <input type="number" name="capacite" value="${param.capacite}"/>
    Date souhaitée: <input type="date" name="date" value="${param.date}"/>
    <input type="submit" value="Filtrer"/>
</form>

<hr/>

<c:forEach var="salle" items="${salles}">
    <h3>${salle.nom} (Capacité: ${salle.capacite})</h3>
    <p>Localisation: ${salle.localisation}</p>

    <!-- Calendrier des réservations -->
    <p>Dates occupées :</p>
    <ul>
        <c:forEach var="res" items="${salleService.getReservationsBySalle(salle.id)}">
            <li>${res.dateDebut} → ${res.dateFin}</li>
        </c:forEach>
    </ul>

    <a href="${pageContext.request.contextPath}/user/reservations?action=add&salleId=${salle.id}">Réserver cette salle</a>
    <hr/>
</c:forEach>
</body>
</html>
