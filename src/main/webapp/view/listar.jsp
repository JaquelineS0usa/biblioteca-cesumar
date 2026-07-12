<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Cadastrar Livro</title></head>
<body>
    <h2>Cadastrar Novo Livro</h2>

    <% String erro = (String) request.getAttribute("erro"); %>
    <% if (erro != null) { %>
        <p style="color:red;"><%= erro %></p>
    <% } %>

    <form action="livros" method="POST">
        Título: <input type="text" name="titulo"><br>
        Autor: <input type="text" name="autor"><br>
        Ano: <input type="text" name="ano"><br>
        ISBN (formato 000-0000000000): <input type="text" name="isbn"><br>
        <button type="submit">Salvar Livro</button>
    </form>
</body>
</html>
