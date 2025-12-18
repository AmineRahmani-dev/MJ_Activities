<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<form action="login" method="post">
    Email: <input type="email" name="email"/><br/>
    Mot de passe: <input type="password" name="password"/><br/>
    <input type="submit" value="Se connecter"/>
</form>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
<a href="forgot-password.jsp">Mot de passe oublié ?</a>
