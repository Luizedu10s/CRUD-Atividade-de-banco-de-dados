<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Cadastrar Estado</title>
        <link rel="stylesheet" href="css/global.css">
    </head>

    <body>

        <div class="container">

            <h2>Cadastrar Estado</h2>

            <form action="cadastrarEstado" method="post">

                <label for="nome">Nome do Estado:</label>
                <input type="text" id="nome" name="nome" required>

                <button type="submit">Salvar</button>

            </form>

            <br>
            <a href="ListEstado">Voltar para Lista</a>

        </div>

    </body>

    </html>