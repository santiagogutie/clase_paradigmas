import java.io.Serializable;

public abstract class ObraArte implements Serializable {
    protected int codigo;
    protected String titulo;
    protected String fechaCreacion;
    protected String dimensiones;
    protected Artista artista;

    public ObraArte(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.fechaCreacion = fechaCreacion;
        this.dimensiones = dimensiones;
        this.artista = artista;
    }

    public int getCodigo() {
        return codigo;
    }

    public abstract String toString();
}
