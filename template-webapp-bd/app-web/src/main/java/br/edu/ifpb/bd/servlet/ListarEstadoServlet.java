package br.edu.ifpb.bd.servlet;

import br.edu.ifpb.bd.dao.EstadoDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

@WebServlet("/ListEstado")
public class ListarEstadoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setAttribute("lista", new EstadoDAO().listar());
            request.getRequestDispatcher("ListEstado.jsp")
                    .forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}