<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Détails Étudiant</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Détails de l'étudiant</h1>
    <table>
        <tr><th>ID</th><td>${etudiant.id_etudiant}</td></tr>
        <tr><th>Nom</th><td>${etudiant.nom}</td></tr>
        <tr><th>Prénom</th><td>${etudiant.prenom}</td></tr>
        <tr><th>CNE</th><td>${etudiant.cne}</td></tr>
        <tr><th>Adresse</th><td>${etudiant.adresse}</td></tr>
        <tr><th>Niveau</th><td>${etudiant.niveau}</td></tr>
    </table>
    <a href="list">Retour à la liste</a>
</div>
</body>
</html>
        <c:forEach items="${etudiants}" var="e">
            <tr>
                <td>${e.id_etudiant}</td>
                <td>${e.nom} ${e.prenom}</td>
                <td>${e.cne}</td>
                <td>${e.niveau}</td>
                <td>
                    <a href="edit?id=${e.id_etudiant}">Éditer</a>
                    <a href="delete?id=${e.id_etudiant}"
                       onclick="return confirm('Supprimer ?')">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <a href="${pageContext.request.contextPath}/index.jsp">Accueil</a>
</div>
</body>
</html>