<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="jakarta.servlet.http.HttpSession" %>
<html>
<head>
    <title>Dashboard Admin - Maison des Jeunes</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%
    HttpSession session = request.getSession(false);
    if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
        response.sendRedirect("login.jsp");
        return;
    }

    String nomAdmin = (String) session.getAttribute("nom");
%>

<h1>Bienvenue, <%= nomAdmin %> !</h1>
<h2>Tableau de bord Administrateur</h2>

<nav>
    <ul>
        <li><a href="list-users.jsp">Gérer les utilisateurs</a></li>
        <li><a href="list-salles.jsp">Gérer les salles</a></li>
        <li><a href="list-reservations.jsp">Consulter les réservations</a></li>
        <li><a href="logout">Déconnexion</a></li>
    </ul>
</nav>

<hr/>

<section>
    <h3>Statistiques rapides</h3>
    <ul>
        <li>Total utilisateurs : ${totalUsers}</li>
        <li>Total salles : ${totalSalles}</li>
        <li>Total réservations : ${totalReservations}</li>
    </ul>
</section>

<section>
    <h3>Actions rapides</h3>
    <ul>
        <li><a href="add-salle.jsp">Ajouter une nouvelle salle</a></li>
        <li><a href="add-user.jsp">Ajouter un nouvel utilisateur</a></li>
    </ul>
</section>

</body>
</html>
