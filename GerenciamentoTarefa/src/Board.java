public class Board {
    public static void main(String[] args) {
        Tarefa t1 = new Tarefa("Estudar Java", "Revisar classes e objetos");
        System.out.println(t1.getTitulo() + " - " + t1.getStatus());

        t1.mudarStatus("EM ANDAMENTO");
        System.out.println(t1.getTitulo() + " - " + t1.getStatus());
    }
}