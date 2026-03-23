package modelos;  // Declaração do pacote

public class Filme {
    
    private String titulo;  
    private String diretor;  
    private int duracao;  // duração em minutos

    // Construtor que recebe título e diretor
    public Filme(String titulo, String diretor) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = 120; // valor padrão em minutos
    }

    // Construtor padrão
    public Filme() {
        this.titulo = "Filme aleatório";
        this.diretor = "Diretor Desconhecido";
        this.duracao = 150; // valor padrão em minutos
    }

    // Construtor completo
    public Filme(String titulo, String diretor, int duracao) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.duracao = duracao;
    }

    // Método que exibe informações do filme
    public void exibirInfo() {
        System.out.println("Filme: " + titulo + " | Diretor: " + diretor + " | Duração: " + duracao + " minutos");
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    @Override
    public String toString() {
        return "Filme [titulo=" + titulo + ", diretor=" + diretor + ", duracao=" + duracao + " minutos]";
    }
}
