package entrenamiento.service;

import entrenamiento.exception.EntrenamientoException;
import entrenamiento.model.Ejercicio;
import entrenamiento.model.EntrenamientoRealizado;
import entrenamiento.model.Rutina;
import entrenamiento.repository.RepositorioEntrenamiento;
import java.time.LocalDate;
import java.util.List;
import usuarios.Usuario;

public class ServicioEntrenamiento {

    // atributo repositorio
    private RepositorioEntrenamiento repositorio;

    // constructor
    public ServicioEntrenamiento(RepositorioEntrenamiento repositorio) throws EntrenamientoException {
        if (repositorio == null) {
            throw new EntrenamientoException("El repositorio es obligatorio");
        }
        this.repositorio = repositorio;
    }

    // registrar ejercicios
    public Ejercicio registrarEjercicio(int id, String nombre, String grupoMuscular) throws EntrenamientoException {
        if (repositorio.buscarEjercicioPorId(id) != null) {
            throw new EntrenamientoException("Ya existe un ejercicio con el id " + id);
        }
        Ejercicio nuevo = new Ejercicio(id, nombre, grupoMuscular);
        repositorio.guardarEjercicio(nuevo);
        return nuevo;
    }

    // crear rutinas
    public Rutina crearRutina(int id, String nombre, List<Integer> idsEjercicios) throws EntrenamientoException {
        if (repositorio.buscarRutinaPorId(id) != null) {
            throw new EntrenamientoException("Ya existe una rutina con el id " + id);
        }
        if (idsEjercicios == null || idsEjercicios.isEmpty()) {
            throw new EntrenamientoException("La rutina debe tener al menos un ejercicio");
        }

        Rutina rutina = new Rutina(id, nombre);
        for (Integer idEjercicio : idsEjercicios) {
            if (idEjercicio == null) {
                throw new EntrenamientoException("El id del ejercicio no puede ser nulo");
            }
            Ejercicio ejercicio = repositorio.buscarEjercicioPorId(idEjercicio);
            if (ejercicio == null) {
                throw new EntrenamientoException("No existe el ejercicio con id " + idEjercicio);
            }
            rutina.agregarEjercicio(ejercicio);
        }

        repositorio.guardarRutina(rutina);
        return rutina;
    }

    // iniciar sesion de entrenamiento
    public EntrenamientoRealizado iniciarEntrenamiento(int idEntrenamiento, Usuario usuario, int idRutina, LocalDate fecha) throws EntrenamientoException {
        if (repositorio.buscarEntrenamientoPorId(idEntrenamiento) != null) {
            throw new EntrenamientoException("Ya existe un entrenamiento con el id " + idEntrenamiento);
        }
        Rutina rutina = repositorio.buscarRutinaPorId(idRutina);
        if (rutina == null) {
            throw new EntrenamientoException("No existe la rutina con id " + idRutina);
        }
        return new EntrenamientoRealizado(idEntrenamiento, usuario, rutina, fecha);
    }

    // registrar series y repeticiones
    public void registrarSerie(EntrenamientoRealizado entrenamiento, int idEjercicio, int repeticiones, double pesoKg) throws EntrenamientoException {
        if (entrenamiento == null) {
            throw new EntrenamientoException("El entrenamiento no puede ser nulo");
        }
        Ejercicio ejercicio = repositorio.buscarEjercicioPorId(idEjercicio);
        if (ejercicio == null) {
            throw new EntrenamientoException("No existe el ejercicio con id " + idEjercicio);
        }
        entrenamiento.agregarSerie(ejercicio, repeticiones, pesoKg);
    }

    // guardar entrenamientos realizados
    public void guardarEntrenamiento(EntrenamientoRealizado entrenamiento) throws EntrenamientoException {
        if (entrenamiento == null) {
            throw new EntrenamientoException("El entrenamiento no puede ser nulo");
        }
        if (entrenamiento.obtenerTotalSeries() == 0) {
            throw new EntrenamientoException("No se puede guardar un entrenamiento sin series");
        }
        if (repositorio.buscarEntrenamientoPorId(entrenamiento.getId()) != null) {
            throw new EntrenamientoException("Este entrenamiento ya fue guardado anteriormente");
        }
        repositorio.guardarEntrenamiento(entrenamiento);
    }

    // seguimiento de actividad fisica
    public List<EntrenamientoRealizado> obtenerSeguimiento(Usuario usuario) throws EntrenamientoException {
        if (usuario == null) {
            throw new EntrenamientoException("El usuario no puede ser nulo");
        }
        return repositorio.buscarEntrenamientosPorUsuario(usuario.getId());
    }

    public double calcularVolumenAcumulado(Usuario usuario) throws EntrenamientoException {
        List<EntrenamientoRealizado> historial = obtenerSeguimiento(usuario);
        double total = 0;
        for (EntrenamientoRealizado e : historial) {
            if (e != null) {
                total += e.calcularVolumenTotal();
            }
        }
        return total;
    }
}