public class Pintura extends ObraArte {
    private String tecnica;

    public Pintura(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista, String tecnica) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.tecnica = tecnica;
    }

    public String toString() {
        return "Pintura [Código=" + codigo + ", Título=" + titulo + ", Fecha=" + fechaCreacion +
               ", Dimensiones=" + dimensiones + ", Técnica=" + tecnica + ", " + artista + "]";
    }
}
