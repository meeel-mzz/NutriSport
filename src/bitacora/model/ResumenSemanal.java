package bitacora.model;

import java.time.LocalDate;
import java.util.List;

public class ResumenSemanal {

    private final int idUsuario;
    private final LocalDate inicioSemana;
    private final LocalDate finSemana;
    private double calorias;
    private double proteinas;
    private double carbohidratos;
    private double grasas;
    private double volumenEntrenamiento;
    private int numeroActividades;

    public ResumenSemanal(int idUsuario, LocalDate inicioSemana,
            List<RegistroBitacora> registros) {

        if (idUsuario <= 0 || inicioSemana == null || registros == null) {
            throw new IllegalArgumentException(
                    "Los datos del resumen son obligatorios");
        }

        this.idUsuario = idUsuario;
        this.inicioSemana = inicioSemana;
        this.finSemana = inicioSemana.plusDays(6);

        calcularResumen(registros);
    }

    private void calcularResumen(List<RegistroBitacora> registros) {

        for (RegistroBitacora registro : registros) {

            boolean perteneceALaSemana =
                    !registro.getFecha().isBefore(inicioSemana)
                    && !registro.getFecha().isAfter(finSemana);

            if (registro.getIdUsuario() == idUsuario
                    && perteneceALaSemana) {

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

    public LocalDate getInicioSemana() {
        return inicioSemana;
    }

    public LocalDate getFinSemana() {
        return finSemana;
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
        return "RESUMEN SEMANAL\n"
                + "Usuario: " + idUsuario + "\n"
                + "Periodo: " + inicioSemana + " al " + finSemana + "\n"
                + "Calorias: " + String.format("%.2f", calorias) + " kcal\n"
                + "Proteinas: " + String.format("%.2f", proteinas) + " g\n"
                + "Carbohidratos: " + String.format("%.2f", carbohidratos) + " g\n"
                + "Grasas: " + String.format("%.2f", grasas) + " g\n"
                + "Volumen de entrenamiento: "
                + String.format("%.2f", volumenEntrenamiento) + "\n"
                + "Numero de actividades: " + numeroActividades;
    }

}