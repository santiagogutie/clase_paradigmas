import java.io.Serializable;

public class Artista implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nombre;
    private String nacionalidad;

    public Artista(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    public String toString() {
        return "Artista [ID=" + id + ", Nombre=" + nombre + ", Nacionalidad=" + nacionalidad + "]";
    }
}