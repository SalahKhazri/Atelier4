<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Étudiants</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Liste des Étudiants</h1>
    <c:if test="${not empty param.msg}">
        <p class="success">${param.msg}</p>
    </c:if>
    <a href="${pageContext.request.contextPath}/etudiant/add" class="btn">Ajouter</a>
    <table>
        <tr>
            <th>ID</th><th>Nom</th><th>CNE</th><th>Niveau</th><th>Actions</th>
        </tr>
        <c:forEach items="${etudiants}" var="e">
            <tr>
                <td>${e.id_etudiant}</td>
                <td>${e.nom} ${e.prenom}</td>
                <td>${e.cne}</td>
                <td>${e.niveau}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/etudiant/edit?id=${e.id_etudiant}">Éditer</a>
                    <a href="${pageContext.request.contextPath}/etudiant/delete?id=${e.id_etudiant}" onclick="return confirm('Supprimer ?')">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <a href="${pageContext.request.contextPath}/index.jsp">Accueil</a>
</div>
</body>
</html>