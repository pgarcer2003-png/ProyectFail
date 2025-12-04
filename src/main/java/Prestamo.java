public class Prestamo {
    private String nombre;
    private String isbn;
    private String id;
    boolean devuelto;

    public Prestamo(String nombre, String libro, String id) {
        this.nombre = nombre;
        this.isbn = libro;
        this.id = id;
        this.devuelto = false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public String getId() {
        return id;
    }
}
