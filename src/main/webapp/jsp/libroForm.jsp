<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Formulario de Libro</title>
</head>
<body>
    <h2>Registrar Libro</h2>
    <form action="libroForm" method="post">
        Título: <input type="text" name="titulo" required><br>
        Autor: <input type="text" name="autor" required><br>
        Estado: <input type="text" name="estado" required><br>
        <input type="submit" value="Registrar">
    </form>
</body>
</html>
