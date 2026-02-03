public class Disco {
    private String titulo;
    private String autor;
    private String genero;
    private int duracion;

    public Disco(String titulo, String autor, String genero, int duracion){
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.duracion = duracion;
    }

    public String getTitulo(){
        return titulo;
    }

    
    @Override
    public String toString() {
        return titulo + "-" + autor + " (" + genero + ", " + duracion + " min)";
    }
}
