package entrenamiento.model;

import entrenamiento.exception.EntrenamientoException;
import java.util.ArrayList;
import java.util.List;

public class Rutina {

    // atributos
    private int id;
    private String nombre;
    private List<Ejercicio> ejercicios;

    // constructor
    public Rutina(int id, String nombre) throws EntrenamientoException {
        if (id <= 0) {
            throw new EntrenamientoException("El id de la rutina debe ser mayor a cero");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new EntrenamientoException("El nombre de la rutina es obligatorio");
        }

        this.id = id;
        this.nombre = nombre.trim();
        this.ejercicios = new ArrayList<>();
    }

    // getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Ejercicio> getEjercicios() {
        return new ArrayList<>(ejercicios);
    }

    // metodos
    public void agregarEjercicio(Ejercicio ejercicio) throws EntrenamientoException {
        if (ejercicio == null) {
            throw new EntrenamientoException("No se puede agregar un ejercicio nulo");
        }
        if (contieneEjercicio(ejercicio.getId())) {
            throw new EntrenamientoException("El ejercicio ya esta en esta rutina");
        }
        ejercicios.add(ejercicio);
    }

    public boolean contieneEjercicio(int idEjercicio) {
        for (Ejercicio e : ejercicios) {
            if (e != null && e.getId() == idEjercicio) {
                return true;
            }
        }
        return false;
    }

    public void mostrarRutina() {
        System.out.println("Rutina: " + nombre);
        if (ejercicios.isEmpty()) {
            System.out.println("  Sin ejercicios registrados");
            return;
        }
        for (Ejercicio e : ejercicios) {
            System.out.println("  - " + e.getNombre() + " [" + e.getGrupoMuscular() + "]");
        }
    }
}