<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Mot de passe oublié</title>
</head>
<body>
    <h2>Mot de passe oublié</h2>
    
    <form action="forgot-password" method="post">
        Email : <input type="email" name="email" required/><br/><br/>
        <input type="submit" value="Réinitialiser le mot de passe"/>
    </form>

    <% 
        String message = (String) request.getAttribute("message");
        String error = (String) request.getAttribute("error");
        if (message != null) {
    %>
        <p style="color:green;"><%= message %></p>
    <% } else if (error != null) { %>
        <p style="color:red;"><%= error %></p>
    <% } %>

    <br/>
    <a href="login.jsp">Retour à la page de connexion</a>
</body>
</html>
