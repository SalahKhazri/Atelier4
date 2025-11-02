<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Ajouter Étudiant</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Ajouter un Étudiant</h1>
    <form action="add" method="post">
        <label>Nom</label>
        <input name="nom" required>
        <label>Prénom</label>
        <input name="prenom">
        <label>CNE</label>
        <input name="cne">
        <label>Adresse</label>
        <input name="adresse">
        <label>Niveau</label>
        <input name="niveau">
        <input type="submit" value="Enregistrer">
    </form>
    <a href="list">Retour à la liste</a>
</div>
</body>
</html>