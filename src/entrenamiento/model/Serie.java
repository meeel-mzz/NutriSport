package entrenamiento.model;

import entrenamiento.exception.EntrenamientoException;

public class Serie {

    // atributos
    private Ejercicio ejercicio;
    private int numeroSerie;
    private int repeticiones;
    private double pesoKg;

    // constructor
    public Serie(Ejercicio ejercicio, int numeroSerie, int repeticiones, double pesoKg) throws EntrenamientoException {
        if (ejercicio == null) {
            throw new EntrenamientoException("La serie debe tener un ejercicio asociado");
        }
        if (numeroSerie <= 0) {
            throw new EntrenamientoException("El numero de serie debe ser mayor a cero");
        }
        if (repeticiones <= 0) {
            throw new EntrenamientoException("Las repeticiones deben ser mayores a cero");
        }
        if (pesoKg < 0) {
            throw new EntrenamientoException("El peso no puede ser negativo");
        }

        this.ejercicio = ejercicio;
        this.numeroSerie = numeroSerie;
        this.repeticiones = repeticiones;
        this.pesoKg = pesoKg;
    }

    // getters
    public Ejercicio getEjercicio() {
        return ejercicio;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    // metodos
    public double calcularVolumen() {
        return repeticiones * pesoKg;
    }

    public void mostrarSerie() {
        System.out.println("  " + ejercicio.getNombre() + " - Serie " + numeroSerie
                + ": " + repeticiones + " reps con " + pesoKg + " kg");
    }
}