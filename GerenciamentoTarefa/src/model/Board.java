package model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private List<Tarefa> tarefas;

    public Board() {
        this.tarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public List<Tarefa> listarPorStatus(String status) {
        List<Tarefa> filtradas = new ArrayList<>();
        for (Tarefa t : tarefas) {
            if (t.getStatus().equals(status)) {
                filtradas.add(t);
            }
        }
        return filtradas;
    }

    public List<Tarefa> getTarefas() {
        return tarefas;
    }
}
