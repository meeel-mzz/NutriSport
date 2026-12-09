package bitacora.service;

import bitacora.model.RegistroBitacora;
import entrenamiento.model.EntrenamientoRealizado;
import nutricion.RegistroComida;
import usuarios.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BitacoraService {

    private List<RegistroBitacora> registros;
    private int siguienteId;

    public BitacoraService() {
        registros = new ArrayList<>();
        siguienteId = 1;
    }

    public void registrarAlimentacion(Usuario usuario,
            LocalDate fecha, RegistroComida comida,
            String descripcion) {

        if (usuario == null || comida == null) {
            throw new IllegalArgumentException(
                    "El usuario y la comida son obligatorios");
        }

        RegistroBitacora registro = new RegistroBitacora(
                siguienteId++,
                usuario.getId(),
                fecha,
                RegistroBitacora.ALIMENTACION,
                descripcion,
                comida.calcularCalorias(),
                comida.calcularProteinas(),
                comida.calcularCarbohidratos(),
                comida.calcularGrasas(),
                0
        );

        registros.add(registro);
    }

    public void registrarEntrenamiento(
            EntrenamientoRealizado entrenamiento,
            String descripcion) {

        if (entrenamiento == null) {
            throw new IllegalArgumentException(
                    "El entrenamiento es obligatorio");
        }

        RegistroBitacora registro = new RegistroBitacora(
                siguienteId++,
                entrenamiento.getUsuario().getId(),
                entrenamiento.getFecha(),
                RegistroBitacora.ENTRENAMIENTO,
                descripcion,
                0, 0, 0, 0,
                entrenamiento.calcularVolumenTotal()
        );

        registros.add(registro);
    }

    public List<RegistroBitacora> obtenerRegistrosUsuario(
            int idUsuario) {

        List<RegistroBitacora> resultado = new ArrayList<>();

        for (RegistroBitacora registro : registros) {
            if (registro.getIdUsuario() == idUsuario) {
                resultado.add(registro);
            }
        }

        return resultado;
    }

    public List<RegistroBitacora> obtenerRegistrosPorFecha(
            int idUsuario, LocalDate fecha) {

        List<RegistroBitacora> resultado = new ArrayList<>();

        for (RegistroBitacora registro : registros) {
            if (registro.getIdUsuario() == idUsuario
                    && registro.getFecha().equals(fecha)) {
                resultado.add(registro);
            }
        }

        return resultado;
    }

    public List<RegistroBitacora> obtenerTodosLosRegistros() {
        return new ArrayList<>(registros);
    }
}