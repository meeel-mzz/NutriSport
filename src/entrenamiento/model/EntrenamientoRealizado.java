package entrenamiento.model;

import entrenamiento.exception.EntrenamientoException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import usuarios.Usuario;

public class EntrenamientoRealizado {

    // atributos
    private int id;
    private Usuario usuario;
    private Rutina rutina;
    private LocalDate fecha;
    private List<Serie> series;

    // constructor
    public EntrenamientoRealizado(int id, Usuario usuario, Rutina rutina, LocalDate fecha) throws EntrenamientoException {
        if (id <= 0) {
            throw new EntrenamientoException("El id del entrenamiento debe ser mayor a cero");
        }
        if (usuario == null) {
            throw new EntrenamientoException("El usuario es obligatorio");
        }
        if (rutina == null) {
            throw new EntrenamientoException("La rutina es obligatoria");
        }
        if (fecha == null) {
            throw new EntrenamientoException("La fecha es obligatoria");
        }

        this.id = id;
        this.usuario = usuario;
        this.rutina = rutina;
        this.fecha = fecha;
        this.series = new ArrayList<>();
    }

    // getters
    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Rutina getRutina() {
        return rutina;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public List<Serie> getSeries() {
        return new ArrayList<>(series);
    }

    // metodos
    public void agregarSerie(Ejercicio ejercicio, int repeticiones, double pesoKg) throws EntrenamientoException {
        if (ejercicio == null) {
            throw new EntrenamientoException("El ejercicio no puede ser nulo");
        }
        if (!rutina.contieneEjercicio(ejercicio.getId())) {
            throw new EntrenamientoException("El ejercicio no pertenece a la rutina seleccionada");
        }

        int numeroSerie = contarSeriesDeEjercicio(ejercicio.getId()) + 1;
        Serie nuevaSerie = new Serie(ejercicio, numeroSerie, repeticiones, pesoKg);
        series.add(nuevaSerie);
    }

    private int contarSeriesDeEjercicio(int idEjercicio) {
        int contador = 0;
        for (Serie s : series) {
            if (s != null && s.getEjercicio().getId() == idEjercicio) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularVolumenTotal() {
        double total = 0;
        for (Serie s : series) {
            if (s != null) {
                total += s.calcularVolumen();
            }
        }
        return total;
    }

    public int obtenerTotalSeries() {
        return series.size();
    }

    public void mostrarResumen() {
        System.out.println("Entrenamiento #" + id + " | Fecha: " + fecha);
        System.out.println("Usuario: " + usuario.getNombre() + " | Rutina: " + rutina.getNombre());
        if (series.isEmpty()) {
            System.out.println("  Sin series registradas");
        } else {
            for (Serie s : series) {
                s.mostrarSerie();
            }
        }
        System.out.println("Total de series: " + obtenerTotalSeries());
        System.out.println("Volumen total levantado: " + calcularVolumenTotal() + " kg");
    }
}