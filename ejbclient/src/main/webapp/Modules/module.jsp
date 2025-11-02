<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Modules</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
  <h1>Liste des Modules</h1>
  <c:if test="${not empty param.msg}">
    <p class="success">${param.msg}</p>
  </c:if>
  <a href="add" class="btn">Ajouter</a>
  <table>
    <tr><th>ID</th><th>Nom</th><th>Coefficient</th><th>Actions</th></tr>
    <c:forEach items="${modules}" var="m">
      <tr>
        <td>${m.id_module}</td>
        <td>${m.nom}</td>
        <td>${m.coefficient}</td>
        <td>
          <a href="edit?id=${m.id_module}">Éditer</a>
          <a href="delete?id=${m.id_module}" onclick="return confirm('Supprimer ?')">Supprimer</a>
        </td>
      </tr>
    </c:forEach>
  </table>
  <a href="${pageContext.request.contextPath}/index.jsp">Accueil</a>
</div>
</body>
</html>
