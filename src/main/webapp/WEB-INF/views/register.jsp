<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<form action="register" method="post">
    Nom: <input type="text" name="nom"/><br/>
    Email: <input type="email" name="email"/><br/>
    Mot de passe: <input type="password" name="password"/><br/>
    Retapez le mot de passe: <input type="password" name="retypePassword"/><br/>
    <input type="submit" value="S'inscrire"/>
</form>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
