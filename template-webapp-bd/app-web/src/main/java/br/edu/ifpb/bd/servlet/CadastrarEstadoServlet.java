package br.edu.ifpb.bd.servlet;

import br.edu.ifpb.bd.dao.EstadoDAO;
import br.edu.ifpb.bd.model.Estado;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/cadastrarEstado")
public class CadastrarEstadoServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");

        Estado estado = new Estado(nome);

        try {
            new EstadoDAO().inserir(estado);
            response.sendRedirect("ListEstado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}