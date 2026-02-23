<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ page import="java.util.List" %>
        <%@ page import="br.edu.ifpb.bd.model.Estado" %>
            <!DOCTYPE html>
            <html>

            <head>
                <meta charset="UTF-8">
                <title>Lista de Estados</title>
                <link rel="stylesheet" href="css/global.css">
            </head>

            <body>

                <div class="container">

                    <h2>Lista de Estados</h2>

                    <a href="FormEstado.jsp">Novo Estado</a>

                    <table>
                        <tr>
                            <th>ID</th>
                            <th>Nome</th>
                            <th>Ações</th>
                        </tr>

                        <% List<Estado> lista = (List<Estado>) request.getAttribute("lista");

                                if (lista != null) {
                                for (Estado e : lista) {
                                %>
                                <tr>
                                    <td>
                                        <%= e.getIdEstado() %>
                                    </td>
                                    <td>
                                        <%= e.getNomeEstado() %>
                                    </td>
                                    <td>
                                        <a class="acao-editar" href="editarEstado?id=<%= e.getIdEstado() %>">
                                            Editar
                                        </a>

                                        |

                                        <a class="acao-excluir" href="excluirEstado?id=<%= e.getIdEstado() %>">
                                            Excluir
                                        </a>
                                    </td>
                                </tr>
                                <% } } %>
                    </table>

                </div>

            </body>

            </html>