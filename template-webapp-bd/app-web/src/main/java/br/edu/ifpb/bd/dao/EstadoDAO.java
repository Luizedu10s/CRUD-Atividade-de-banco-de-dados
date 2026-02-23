package br.edu.ifpb.bd.dao;

import br.edu.ifpb.bd.model.Estado;
import br.edu.ifpb.bd.util.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstadoDAO {

    public void inserir(Estado estado) throws Exception {
        String sql = "INSERT INTO estado (nome_estado) VALUES (?)";

        try (Connection conn = Conexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.getNomeEstado());
            stmt.executeUpdate();
        }
    }

    public List<Estado> listar() throws Exception {

        List<Estado> lista = new ArrayList<>();
        String sql = "SELECT * FROM estado";

        try (Connection conn = Conexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Estado e = new Estado(
                        rs.getInt("id_estado"),
                        rs.getString("nome_estado"));
                lista.add(e);
            }
        }

        return lista;
    }

    public void excluir(int id) throws Exception {
        String sql = "DELETE FROM estado WHERE id_estado = ?";

        try (Connection conn = Conexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public Estado buscarPorId(int id) throws Exception {

        String sql = "SELECT * FROM estado WHERE id_estado = ?";

        try (Connection conn = Conexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Estado(
                        rs.getInt("id_estado"),
                        rs.getString("nome_estado"));
            }
        }

        return null;
    }

    public void atualizar(Estado estado) throws Exception {

        String sql = "UPDATE estado SET nome_estado=? WHERE id_estado=?";

        try (Connection conn = Conexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, estado.getNomeEstado());
            stmt.setInt(2, estado.getIdEstado());

            stmt.executeUpdate();
        }
    }
}