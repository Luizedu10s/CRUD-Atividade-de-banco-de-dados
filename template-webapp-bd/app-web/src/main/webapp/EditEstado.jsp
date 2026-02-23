<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="br.edu.ifpb.bd.model.Estado" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta charset="UTF-8">
            <title>Editar Estado</title>
            <link rel="stylesheet" href="css/global.css">
        </head>

        <body>

            <div class="container">

                <% Estado estado=(Estado) request.getAttribute("estado"); %>

                    <h2>Editar Estado</h2>

                    <form action="editarEstado" method="post">

                        <input type="hidden" name="id" value="<%= estado.getIdEstado() %>">

                        <label for="nome">Nome do Estado:</label>
                        <input type="text" id="nome" name="nome" value="<%= estado.getNomeEstado() %>" required>

                        <button type="submit">Atualizar</button>

                    </form>

                    <br>
                    <a href="ListEstado">Voltar para Lista</a>

            </div>

        </body>

        </html>