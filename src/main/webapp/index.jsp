<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="dz.univ.tp.PageAccueil" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>CI Webapp</title>
</head>
<body>
  <h1><%= new PageAccueil().titre(4) %> (TP5)</h1>
  <p>Cette version a été envoyée sur GitHub par un push.</p>
  <p>Application déployée par la chaîne GitHub → Jenkins → Maven → Tomcat 11.</p>
</body>
</html>
