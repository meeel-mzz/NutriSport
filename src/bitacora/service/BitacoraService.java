
package bitacora.service;

import bitacora.model.RegistroBitacora;
import bitacora.model.ResumenDiario;
import bitacora.model.ResumenSemanal;
import bitacora.repository.ArchivoBitacora;
import entrenamiento.model.EntrenamientoRealizado;
import nutricion.RegistroComida;
import usuarios.Usuario;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BitacoraService {

    private final List<RegistroBitacora> registros;
    private int siguienteId;
    private final ArchivoBitacora archivo;

    public BitacoraService() {
        this("datos/bitacora.txt");
    }

    public BitacoraService(String nombreArchivo) {
        archivo = new ArchivoBitacora(nombreArchivo);
        siguienteId = 1;

        try {
            registros = archivo.leerTodos();

            for (RegistroBitacora registro : registros) {
                if (registro.getIdRegistro() >= siguienteId) {
                    siguienteId = registro.getIdRegistro() + 1;
                }
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo cargar la bitacora", e);
        }
    }

    public void registrarAlimentacion(
            Usuario usuario,
            LocalDate fecha,
            RegistroComida comida,
            String descripcion) {

        if (usuario == null || comida == null
                || fecha == null
                || descripcion == null
                || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El usuario, la comida, la fecha y la descripcion son obligatorios");
        }

        RegistroBitacora registro = new RegistroBitacora(
                siguienteId,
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

        guardarRegistro(registro);
    }

    public void registrarEntrenamiento(
            EntrenamientoRealizado entrenamiento,
            String descripcion) {

        if (entrenamiento == null
                || entrenamiento.getUsuario() == null) {
            throw new IllegalArgumentException(
                    "El entrenamiento y su usuario son obligatorios");
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripcion del entrenamiento es obligatoria");
        }

        RegistroBitacora registro = new RegistroBitacora(
                siguienteId,
                entrenamiento.getUsuario().getId(),
                entrenamiento.getFecha(),
                RegistroBitacora.ENTRENAMIENTO,
                descripcion,
                0, 0, 0, 0,
                entrenamiento.calcularVolumenTotal()
        );

        guardarRegistro(registro);
    }

    private void guardarRegistro(RegistroBitacora registro) {
        try {
            archivo.guardar(registro);
            registros.add(registro);
            siguienteId++;

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo guardar el registro", e);
        }
    }

    public List<RegistroBitacora> obtenerRegistrosUsuario(
            int idUsuario) {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException(
                    "El id del usuario debe ser mayor a cero");
        }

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

        if (idUsuario <= 0 || fecha == null) {
            throw new IllegalArgumentException(
                    "El id del usuario y la fecha son obligatorios");
        }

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

    public ResumenDiario generarResumenDiario(
            int idUsuario, LocalDate fecha) {

        List<RegistroBitacora> registros =
                obtenerRegistrosPorFecha(idUsuario, fecha);

        return new ResumenDiario(idUsuario, fecha, registros);
    }

    public ResumenSemanal generarResumenSemanal(
            int idUsuario, LocalDate inicioSemana) {

        List<RegistroBitacora> registros =
                obtenerRegistrosUsuario(idUsuario);

        return new ResumenSemanal(idUsuario, inicioSemana, registros);
    }
}
