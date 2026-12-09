
package bitacora.model;

import java.time.LocalDate;
import java.util.List;

public class ResumenDiario {

    private final int idUsuario;
    private final LocalDate fecha;
    private double calorias;
    private double proteinas;
    private double carbohidratos;
    private double grasas;
    private double volumenEntrenamiento;
    private int numeroActividades;

    public ResumenDiario(int idUsuario, LocalDate fecha,
            List<RegistroBitacora> registros) {

        if (idUsuario <= 0 || fecha == null || registros == null) {
            throw new IllegalArgumentException(
                    "Los datos del resumen son obligatorios");
        }

        this.idUsuario = idUsuario;
        this.fecha = fecha;

        calorias = 0;
        proteinas = 0;
        carbohidratos = 0;
        grasas = 0;
        volumenEntrenamiento = 0;
        numeroActividades = 0;

        calcularResumen(registros);
    }

    private void calcularResumen(List<RegistroBitacora> registros) {

        for (RegistroBitacora registro : registros) {

            if (registro.getIdUsuario() == idUsuario
                    && registro.getFecha().equals(fecha)) {

                calorias += registro.getCalorias();
                proteinas += registro.getProteinas();
                carbohidratos += registro.getCarbohidratos();
                grasas += registro.getGrasas();
                volumenEntrenamiento +=
                        registro.getVolumenEntrenamiento();

                numeroActividades++;
            }
        }
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public LocalDate getFecha() {
        return fecha;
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

    public int getNumeroActividades() {
        return numeroActividades;
    }

    
    public String mostrarResumen() {
        return "RESUMEN DIARIO\n"
                + "Usuario: " + idUsuario + "\n"
                + "Fecha: " + fecha + "\n"
                + "Calorias: " + String.format("%.2f", calorias) + " kcal\n"
                + "Proteinas: " + String.format("%.2f", proteinas) + " g\n"
                + "Carbohidratos: " + String.format("%.2f", carbohidratos) + " g\n"
                + "Grasas: " + String.format("%.2f", grasas) + " g\n"
                + "Volumen de entrenamiento: "
                + String.format("%.2f", volumenEntrenamiento) + "\n"
                + "Numero de actividades: " + numeroActividades;
    }

}
