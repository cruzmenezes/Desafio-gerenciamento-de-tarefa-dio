class Tarefa {
    private String titulo;
    private String descricao;
    private String status; // "A FAZER", "EM ANDAMENTO", "CONCLUÍDO"

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "A FAZER";
    }

    public void mudarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getStatus() {
        return status;
    }
}


