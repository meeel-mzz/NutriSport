package entrenamiento.repository;

import entrenamiento.model.Ejercicio;
import entrenamiento.model.EntrenamientoRealizado;
import entrenamiento.model.Rutina;
import java.util.ArrayList;
import java.util.List;

public class RepositorioEntrenamientoMemoria implements RepositorioEntrenamiento {

    // listas en memoria
    private List<Ejercicio> ejercicios;
    private List<Rutina> rutinas;
    private List<EntrenamientoRealizado> entrenamientos;

    // constructor
    public RepositorioEntrenamientoMemoria() {
        this.ejercicios = new ArrayList<>();
        this.rutinas = new ArrayList<>();
        this.entrenamientos = new ArrayList<>();
    }

    // metodos de ejercicios
    @Override
    public void guardarEjercicio(Ejercicio ejercicio) {
        if (ejercicio != null && buscarEjercicioPorId(ejercicio.getId()) == null) {
            ejercicios.add(ejercicio);
        }
    }

    @Override
    public Ejercicio buscarEjercicioPorId(int id) {
        for (Ejercicio e : ejercicios) {
            if (e != null && e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    @Override
    public List<Ejercicio> listarEjercicios() {
        return new ArrayList<>(ejercicios);
    }

    // metodos de rutinas
    @Override
    public void guardarRutina(Rutina rutina) {
        if (rutina != null && buscarRutinaPorId(rutina.getId()) == null) {
            rutinas.add(rutina);
        }
    }

    @Override
    public Rutina buscarRutinaPorId(int id) {
        for (Rutina r : rutinas) {
            if (r != null && r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    // metodos de entrenamientos
    @Override
    public void guardarEntrenamiento(EntrenamientoRealizado entrenamiento) {
        if (entrenamiento != null && buscarEntrenamientoPorId(entrenamiento.getId()) == null) {
            entrenamientos.add(entrenamiento);
        }
    }

    @Override
    public EntrenamientoRealizado buscarEntrenamientoPorId(int id) {
        for (EntrenamientoRealizado e : entrenamientos) {
            if (e != null && e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    @Override
    public List<EntrenamientoRealizado> buscarEntrenamientosPorUsuario(int idUsuario) {
        List<EntrenamientoRealizado> resultado = new ArrayList<>();
        for (EntrenamientoRealizado e : entrenamientos) {
            if (e != null && e.getUsuario() != null && e.getUsuario().getId() == idUsuario) {
                resultado.add(e);
            }
        }
        return resultado;
    }
}