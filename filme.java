public class filme {
    // Atributos
    private String titulo;
    private String diretor;
    private int anoLancamento;
    private String genero;
    private int duracaoMinutos;

    // Construtores

    public filme (String titulo, String diretor, int anoLancamento, String genero, int duracaoMinutos) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.anoLancamento = anoLancamento;
        this.genero = genero;
        this.duracaoMinutos = duracaoMinutos;
    }

    // Métodos

    public void play() {
        System.out.println("Reproduzindo o filme " + titulo);
    }

    public void pausar() {
        System.out.println("Filme " + titulo + " pausado");
    }

    // Getters e Setters

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }
}
