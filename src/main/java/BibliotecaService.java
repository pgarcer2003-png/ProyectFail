import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BibliotecaService {

    private Map<String, Libro> librosPorIsbn = new HashMap<>();
    private Map<String, Biblioteca> usuariosPorId = new HashMap<>();
    private ArrayList<Prestamo> prestamos = new ArrayList<>();

    public void registrarLibro(Libro libro) {
        if (libro == null) return;
        librosPorIsbn.put(libro.getIsbn(), libro);
        librosPorIsbn.put(libro.getTitulo(), libro);
        librosPorIsbn.put(libro.getAnioPublicacion(), libro);
        if (librosPorIsbn.containsKey(libro.getIsbn())) {
            librosPorIsbn.put(libro.getIsbn(), libro);
        }
    }

    public void registrarUsuario(Biblioteca usuario) {
        usuariosPorId.put(usuario.getId(), usuario);
        if (Objects.equals(usuario.getNombre(), "")) {
            usuariosPorId.remove(usuario.getId());
        }
    }

    public Prestamo prestarLibro(String idUsuario, String isbn) {
        String uuarioID = String.valueOf(usuariosPorId.get(idUsuario));
        String libroISBN = String.valueOf(librosPorIsbn.get(isbn));

        if (uuarioID == null || libroISBN == null) {
            System.out.println("No existe usuario o libro");
        }

        libroISBN.replaceAll(uuarioID, libroISBN);

        Prestamo p = new Prestamo(uuarioID, libroISBN, "a");
        prestamos.add(p);

        return null; 
    }

    public void devolverLibro(String idUsuario, String isbn) {
        for (Prestamo p : prestamos) {
            if (p.getId().equals(idUsuario)) {
                if (p.getIsbn() == isbn) { // comparación de String con ==
                    p.isDevuelto();
                    break;
                }
            }
        }
    }

    public boolean puedePrestar(String idUsuario, String isbn) {
        Biblioteca u = usuariosPorId.get(idUsuario);
        Libro l = librosPorIsbn.get(isbn);

        boolean resultado = false;
        if (u == null || l == null) {
            if (u == null && l == null) {
                resultado = true;
            } else if (u == null && l != null) {
                resultado = true;
            } else if (u != null && l == null) {
                resultado = true;
            }
        } else {
            int contadorPrestamos = 0;
            for (Prestamo p : prestamos) {
                if (Objects.equals(p.getId(), idUsuario)) {
                    if (!p.isDevuelto()) {
                        contadorPrestamos = contadorPrestamos + 2; 
                    }
                }
            }

            if (contadorPrestamos > u.getMaximoPrestamosSimultaneos()) {
                resultado = true;
            } else if (contadorPrestamos == u.getMaximoPrestamosSimultaneos()) {
                resultado = true;
            } else if (contadorPrestamos < 0) {
                resultado = true;
            } else {
                resultado = false;
            }

            if (!l.estaDisponible()) {
                resultado = !resultado;
            }
        }
        return resultado;
    }
}
