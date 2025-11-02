<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Ajouter Note</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Ajouter une Note</h1>
    <form action="add" method="post">
        <label>Étudiant</label>
        <select name="etudiantId" required>
            <c:forEach items="${etudiants}" var="e">
                <option value="${e.id_etudiant}">${e.nom} ${e.prenom}</option>
            </c:forEach>
        </select>
        <label>Module</label>
        <select name="moduleId" required>
            <c:forEach items="${modules}" var="m">
                <option value="${m.id_module}">${m.nom} (coef: ${m.coefficient})</option>
            </c:forEach>
        </select>
        <label>Note</label>
        <input name="note" type="number" step="0.01" required>
        <input type="submit" value="Enregistrer">
    </form>
    <a href="list">Retour à la liste</a>
</div>
</body>
</html>