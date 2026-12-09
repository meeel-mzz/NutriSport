
package bitacora.model;

import java.time.LocalDate;

public class RegistroBitacora {

    public static final String ALIMENTACION = "ALIMENTACION";
    public static final String ENTRENAMIENTO = "ENTRENAMIENTO";

private final int idUsuario;
private final LocalDate fecha;
private final String tipo;
private final String descripcion;
private final double calorias;
private final double proteinas;
private final double carbohidratos;
private final double grasas;
private final double volumenEntrenamiento;
private final int idRegistro;

    public RegistroBitacora(int idRegistro, int idUsuario, LocalDate fecha,
            String tipo, String descripcion, double calorias,
            double proteinas, double carbohidratos,
            double grasas, double volumenEntrenamiento) {

        if (idRegistro <= 0) {
            throw new IllegalArgumentException(
            "El id del registro debe ser mayor a cero");
}
        if (idUsuario <= 0) {
            throw new IllegalArgumentException(
                    "El id del usuario debe ser mayor a cero");
        }
        if (fecha == null) {
            throw new IllegalArgumentException(
                    "La fecha es obligatoria");
        }
        if (!ALIMENTACION.equals(tipo)
                && !ENTRENAMIENTO.equals(tipo)) {
            throw new IllegalArgumentException(
                    "El tipo de registro no es valido");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripcion es obligatoria");
        }

        validarCantidad(calorias, "calorias");
        validarCantidad(proteinas, "proteinas");
        validarCantidad(carbohidratos, "carbohidratos");
        validarCantidad(grasas, "grasas");
        validarCantidad(volumenEntrenamiento, "volumen");
        
        this.idRegistro = idRegistro;
        this.idUsuario = idUsuario;
        this.fecha = fecha;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.calorias = calorias;
        this.proteinas = proteinas;
        this.carbohidratos = carbohidratos;
        this.grasas = grasas;
        this.volumenEntrenamiento = volumenEntrenamiento;
    }

    private void validarCantidad(double valor, String campo) {
    if (Double.isNaN(valor) || Double.isInfinite(valor)
            || valor < 0) {
        throw new IllegalArgumentException(
                "La cantidad de " + campo
                + " debe ser un numero finito y no negativo");
    }
}

    public int getIdRegistro() {
        return idRegistro;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getCalorias() {
        return calorias;
    }

    public double getProteinas() {
        return proteinas;
    }

    public double getCarbohidratos() {
        return carbohidratos;
    }

    public double getGrasas() {
        return grasas;
    }

    public double getVolumenEntrenamiento() {
        return volumenEntrenamiento;
    }
}
