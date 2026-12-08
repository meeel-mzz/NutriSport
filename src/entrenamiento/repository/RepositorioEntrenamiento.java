package entrenamiento.repository;

import entrenamiento.model.Ejercicio;
import entrenamiento.model.EntrenamientoRealizado;
import entrenamiento.model.Rutina;
import java.util.List;

public interface RepositorioEntrenamiento {

    void guardarEjercicio(Ejercicio ejercicio);
    Ejercicio buscarEjercicioPorId(int id);
    List<Ejercicio> listarEjercicios();

    void guardarRutina(Rutina rutina);
    Rutina buscarRutinaPorId(int id);

    void guardarEntrenamiento(EntrenamientoRealizado entrenamiento);
    EntrenamientoRealizado buscarEntrenamientoPorId(int id);
    List<EntrenamientoRealizado> buscarEntrenamientosPorUsuario(int idUsuario);
}