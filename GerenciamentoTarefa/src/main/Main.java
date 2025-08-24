package main;

import model.Board;
import view.TaskBoardUI;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        TaskBoardUI ui = new TaskBoardUI(board);
        ui.setVisible(true);
    }
}
