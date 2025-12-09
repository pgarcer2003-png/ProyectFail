import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestar {

    private Biblioteca usuario;
    private Libro libro;
    private LocalDate fechaInicio;
    private LocalDate fechaFinEstimada;
    private boolean devuelto;

    public Prestar(Biblioteca usuario, Libro libro, LocalDate fechaInicio, LocalDate fechaFinEstimada) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaInicio = fechaInicio;
        this.fechaFinEstimada = fechaFinEstimada;
        this.devuelto = false;
    }

    public Biblioteca getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFinEstimada() {
        return fechaFinEstimada;
    }

    public boolean isDevuelto() {
        return devuelto;
    }

    public void marcarDevuelto() {
        devuelto = true;
        libro.devolver();
    }

    public int calcularRetrasoEnDias(LocalDate hoy) {
        if (hoy == null) {
            return -1;
        }
        long dias = ChronoUnit.DAYS.between(fechaFinEstimada, hoy);
        return (int) Math.max(dias, 0); // si es negativo, devuelve 0
    }
}
