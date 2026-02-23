package br.edu.ifpb.bd.servlet;

import java.io.IOException;
import br.edu.ifpb.bd.dao.EstadoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/excluirEstado")
public class ExcluirEstadoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            new EstadoDAO().excluir(id);
            response.sendRedirect("ListEstado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
