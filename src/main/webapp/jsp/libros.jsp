<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Lista de Libros</title>
</head>
<body>
    <h2>Libros Registrados</h2>
    <a href="libroForm">Registrar nuevo libro</a>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Título</th>
            <th>Autor</th>
            <th>Estado</th>
        </tr>
        <c:forEach var="libro" items="${libros}">
            <tr>
                <td>${libro.id}</td>
                <td>${libro.titulo}</td>
                <td>${libro.autor}</td>
                <td>${libro.estado}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
