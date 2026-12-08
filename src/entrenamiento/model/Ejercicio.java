package entrenamiento.model;

import entrenamiento.exception.EntrenamientoException;

public class Ejercicio {

    // atributos
    private int id;
    private String nombre;
    private String grupoMuscular;

    // constructor
    public Ejercicio(int id, String nombre, String grupoMuscular) throws EntrenamientoException {
        if (id <= 0) {
            throw new EntrenamientoException("El id del ejercicio debe ser mayor a cero");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new EntrenamientoException("El nombre del ejercicio es obligatorio");
        }
        if (grupoMuscular == null || grupoMuscular.trim().isEmpty()) {
            throw new EntrenamientoException("El grupo muscular es obligatorio");
        }

        this.id = id;
        this.nombre = nombre.trim();
        this.grupoMuscular = grupoMuscular.trim();
    }

    // getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    // metodos
    public void mostrarEjercicio() {
        System.out.println("Ejercicio " + id + ": " + nombre + " - " + grupoMuscular);
    }
}