@Tabela("tarefas")

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa(int id, String titulo, String descricao) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }

    // getters
    public int getId()          { return id; }
    public String getTitulo()   { return titulo; }
    public boolean isConcluida(){ return concluida; }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - concluída: " + concluida;
    }
}