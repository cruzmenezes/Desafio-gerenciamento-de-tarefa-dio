package model;

public class Tarefa {
    private String titulo;
    private String descricao;
    private String status; // "A FAZER", "EM ANDAMENTO", "CONCLUÍDO"

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "A FAZER"; // status inicial
    }

    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getStatus() { return status; }

    public void mudarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    @Override
    public String toString() {
        return titulo + " (" + status + ")";
    }
}
