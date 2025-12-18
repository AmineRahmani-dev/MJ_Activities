<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Recherche de Salle</title>
</head>
<body>
<h2>Recherche de Salle</h2>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/user/recherche" method="post">
    Type de salle :
    <input type="text" name="typeSalle" placeholder="Salle de réunion, informatique..." required/><br/><br/>
    Capacité :
    <input type="number" name="capacite" placeholder="Nombre de personnes"/><br/><br/>
    <input type="submit" value="Rechercher"/>
</form>
</body>
</html>
