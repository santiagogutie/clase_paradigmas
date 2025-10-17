public class Escultura extends ObraArte {
    private String material;

    public Escultura(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista, String material) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.material = material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String toString() {
        return "Escultura [Código=" + codigo + ", Título=" + titulo + ", Fecha=" + fechaCreacion +
               ", Dimensiones=" + dimensiones + ", Material=" + material + ", " + artista + "]";
    }
}
