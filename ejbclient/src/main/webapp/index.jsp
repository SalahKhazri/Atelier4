<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Gestion Académique</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>Gestion Académique</h1>
    <div class="menu">
        <a href="${pageContext.request.contextPath}/etudiant/list">Étudiants</a>
        <a href="${pageContext.request.contextPath}/module/list">Modules</a>
        <a href="${pageContext.request.contextPath}/suivie/list">Suivi des Notes</a>
    </div>
</div>
</body>
</html>