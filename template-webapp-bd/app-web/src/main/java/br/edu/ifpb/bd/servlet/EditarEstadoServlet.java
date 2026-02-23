package br.edu.ifpb.bd.servlet;

import java.io.IOException;
import br.edu.ifpb.bd.dao.EstadoDAO;
import br.edu.ifpb.bd.model.Estado;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/editarEstado")
public class EditarEstadoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Estado estado = new EstadoDAO().buscarPorId(id);
            request.setAttribute("estado", estado);
            request.getRequestDispatcher("EditEstado.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String nome = request.getParameter("nome");

        Estado estado = new Estado(id, nome);

        try {
            new EstadoDAO().atualizar(estado);
            response.sendRedirect(request.getContextPath() + "/ListEstado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}