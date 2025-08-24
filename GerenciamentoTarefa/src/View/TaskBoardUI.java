package view;

import model.Board;
import model.Tarefa;

import javax.swing.*;
import java.awt.*;

public class TaskBoardUI extends JFrame {
    private Board board;
    private DefaultListModel<Tarefa> modeloAFazer, modeloEmAndamento, modeloConcluido;
    private JList<Tarefa> listaAFazer, listaEmAndamento, listaConcluido;

    public TaskBoardUI(Board board) {
        this.board = board;

        setTitle("Board de Tarefas");
        setSize(900, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Painel central com 3 colunas
        JPanel painelListas = new JPanel(new GridLayout(1, 3));

        modeloAFazer = new DefaultListModel<>();
        modeloEmAndamento = new DefaultListModel<>();
        modeloConcluido = new DefaultListModel<>();

        listaAFazer = new JList<>(modeloAFazer);
        listaEmAndamento = new JList<>(modeloEmAndamento);
        listaConcluido = new JList<>(modeloConcluido);

        painelListas.add(new JScrollPane(listaAFazer));
        painelListas.add(new JScrollPane(listaEmAndamento));
        painelListas.add(new JScrollPane(listaConcluido));

        add(painelListas, BorderLayout.CENTER);

        // Menu para adicionar tarefa
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Opções");
        JMenuItem addTarefa = new JMenuItem("Nova Tarefa");
        addTarefa.addActionListener(e -> novaTarefa());
        menu.add(addTarefa);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Painel inferior com botões de ação
        JPanel painelBotoes = new JPanel();
        JButton btnMoverParaAndamento = new JButton("Mover para Em Andamento");
        JButton btnMoverParaConcluido = new JButton("Mover para Concluído");
        JButton btnMoverParaAFazer = new JButton("Mover para A Fazer");

        // Listeners dos botões
        btnMoverParaAndamento.addActionListener(e -> moverTarefa("EM ANDAMENTO"));
        btnMoverParaConcluido.addActionListener(e -> moverTarefa("CONCLUÍDO"));
        btnMoverParaAFazer.addActionListener(e -> moverTarefa("A FAZER"));

        painelBotoes.add(btnMoverParaAFazer);
        painelBotoes.add(btnMoverParaAndamento);
        painelBotoes.add(btnMoverParaConcluido);

        add(painelBotoes, BorderLayout.SOUTH);

        atualizarListas();
    }

    private void novaTarefa() {
        String titulo = JOptionPane.showInputDialog(this, "Título da Tarefa:");
        String descricao = JOptionPane.showInputDialog(this, "Descrição da Tarefa:");
        if (titulo != null && !titulo.isEmpty()) {
            Tarefa t = new Tarefa(titulo, descricao);
            board.adicionarTarefa(t);
            atualizarListas();
        }
    }

    private void moverTarefa(String novoStatus) {
        // Verifica em qual lista está selecionada a tarefa
        Tarefa selecionada = null;

        if (!listaAFazer.isSelectionEmpty()) {
            selecionada = listaAFazer.getSelectedValue();
        } else if (!listaEmAndamento.isSelectionEmpty()) {
            selecionada = listaEmAndamento.getSelectedValue();
        } else if (!listaConcluido.isSelectionEmpty()) {
            selecionada = listaConcluido.getSelectedValue();
        }

        if (selecionada != null) {
            selecionada.mudarStatus(novoStatus);
            atualizarListas();
        } else {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa primeiro!");
        }
    }

    private void atualizarListas() {
        modeloAFazer.clear();
        modeloEmAndamento.clear();
        modeloConcluido.clear();

        for (Tarefa t : board.getTarefas()) {
            switch (t.getStatus()) {
                case "A FAZER" -> modeloAFazer.addElement(t);
                case "EM ANDAMENTO" -> modeloEmAndamento.addElement(t);
                case "CONCLUÍDO" -> modeloConcluido.addElement(t);
            }
        }
    }
}
