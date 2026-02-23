package br.edu.ifpb.bd.model;

public class Estado {

    private int idEstado;
    private String nomeEstado;

    public Estado() {
    }

    // Cadastro (sem id)
    public Estado(String nomeEstado) {
        this.nomeEstado = nomeEstado;
    }

    // Edição (com id)
    public Estado(int idEstado, String nomeEstado) {
        this.idEstado = idEstado;
        this.nomeEstado = nomeEstado;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public String getNomeEstado() {
        return nomeEstado;
    }

    public void setNomeEstado(String nomeEstado) {
        this.nomeEstado = nomeEstado;
    }
}