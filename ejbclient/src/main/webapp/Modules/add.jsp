<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Ajouter Module</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Ajouter un Module</h1>
    <form action="add" method="post">
        <label>Nom du module</label>
        <input name="nom" required>
        <label>Coefficient</label>
        <input name="coeff" type="number" step="0.1">
        <input type="submit" value="Enregistrer">
    </form>
    <a href="list">Retour à la liste</a>
</div>
</body>
</html>