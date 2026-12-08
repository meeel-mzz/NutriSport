package entrenamiento;

import entrenamiento.exception.EntrenamientoException;
import entrenamiento.model.EntrenamientoRealizado;
import entrenamiento.model.Rutina;
import entrenamiento.repository.RepositorioEntrenamiento;
import entrenamiento.repository.RepositorioEntrenamientoMemoria;
import entrenamiento.service.ServicioEntrenamiento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import usuarios.PerfilFisico;
import usuarios.Usuario;

public class PruebaEntrenamiento {

    public static void main(String[] args) {
        try {
            // crear usuario de prueba
            PerfilFisico perfil = new PerfilFisico(20, 170, "Moderada", "Ganar masa muscular");
            Usuario usuario = new Usuario(1, "Carlos", "carlos@gmail.com", perfil);

            // inicializar repositorio y servicio
            RepositorioEntrenamiento repo = new RepositorioEntrenamientoMemoria();
            ServicioEntrenamiento servicio = new ServicioEntrenamiento(repo);

            // registrar ejercicios
            servicio.registrarEjercicio(1, "Sentadilla", "Pierna");
            servicio.registrarEjercicio(2, "Press de banca", "Pecho");
            servicio.registrarEjercicio(3, "Dominadas", "Espalda");

            // crear rutina
            List<Integer> ids = new ArrayList<>();
            ids.add(1);
            ids.add(2);
            ids.add(3);
            Rutina rutina = servicio.crearRutina(101, "Full Body A", ids);
            rutina.mostrarRutina();

            // registrar entrenamiento con series y repeticiones
            EntrenamientoRealizado sesion = servicio.iniciarEntrenamiento(
                    1001, usuario, rutina.getId(), LocalDate.of(2026, 12, 8)
            );
            servicio.registrarSerie(sesion, 1, 10, 80.0);
            servicio.registrarSerie(sesion, 1, 8, 85.0);
            servicio.registrarSerie(sesion, 2, 10, 60.0);
            servicio.registrarSerie(sesion, 3, 12, 0.0);

            // guardar entrenamiento
            servicio.guardarEntrenamiento(sesion);

            // mostrar seguimiento de actividad fisica
            System.out.println("\n--- SEGUIMIENTO DE ACTIVIDAD ---");
            List<EntrenamientoRealizado> historial = servicio.obtenerSeguimiento(usuario);
            for (EntrenamientoRealizado e : historial) {
                e.mostrarResumen();
            }
            System.out.println("Volumen acumulado del usuario: " + servicio.calcularVolumenAcumulado(usuario) + " kg");

            // prueba de manejo de errores sin detener la aplicacion
            System.out.println("\n--- PRUEBA DE ERRORES ---");
            try {
                servicio.registrarSerie(sesion, 1, -5, 50.0);
            } catch (EntrenamientoException e) {
                System.out.println("Error controlado: " + e.getMessage());
            }

            try {
                servicio.registrarEjercicio(1, "Duplicado", "Pierna");
            } catch (EntrenamientoException e) {
                System.out.println("Error controlado: " + e.getMessage());
            }

            System.out.println("La aplicacion siguio ejecutandose correctamente");

        } catch (EntrenamientoException e) {
            System.out.println("Ocurrio un problema en el modulo de entrenamiento: " + e.getMessage());
        }
    }
}
