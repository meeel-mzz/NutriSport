

package bitacora;

import bitacora.model.RegistroBitacora;
import bitacora.service.BitacoraService;
import nutricion.Alimento;
import nutricion.RegistroComida;
import usuarios.PerfilFisico;
import usuarios.Usuario;
import entrenamiento.exception.EntrenamientoException;
import entrenamiento.model.Ejercicio;
import entrenamiento.model.Rutina;
import entrenamiento.model.EntrenamientoRealizado;

import java.time.LocalDate;
import java.util.List;

public class PruebaBitacora {

    public static void main(String[] args)
            throws EntrenamientoException {

        PerfilFisico perfil = new PerfilFisico(
                20, 1.70, "MODERADO", "MANTENER PESO");

        Usuario usuario = new Usuario(
                1, "Usuario Prueba",
                "prueba@nutrisport.com", perfil);

        PerfilFisico perfil2 = new PerfilFisico(
                22, 1.65, "BAJO", "MANTENER PESO");

        Usuario usuario2 = new Usuario(
                2, "Segundo Usuario",
                "prueba2@nutrisport.com", perfil2);

        RegistroComida comida = new RegistroComida();

        Alimento alimento = new Alimento(
                "Avena", 389, 16.9, 66.3, 6.9);

        comida.agregarAlimento(alimento, 100);

        Ejercicio sentadilla = new Ejercicio(
                1, "Sentadilla", "Piernas");

        Rutina rutina = new Rutina(
                1, "Rutina de piernas");

        rutina.agregarEjercicio(sentadilla);

        EntrenamientoRealizado entrenamiento =
                new EntrenamientoRealizado(
                        1, usuario, rutina, LocalDate.now());

        entrenamiento.agregarSerie(sentadilla, 10, 40);
        entrenamiento.agregarSerie(sentadilla, 10, 40);
        entrenamiento.agregarSerie(sentadilla, 10, 40);

        BitacoraService servicio =
                new BitacoraService("datos/bitacora_prueba.txt");

        try {
            servicio.obtenerRegistrosUsuario(0);
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Error controlado: " + e.getMessage());
        }

        try {
            servicio.obtenerRegistrosPorFecha(1, null);
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Error controlado: " + e.getMessage());
        }

        servicio.registrarAlimentacion(
                usuario,
                LocalDate.now(),
                comida,
                "Desayuno de prueba");

        servicio.registrarEntrenamiento(
                entrenamiento,
                "Rutina de piernas");

        servicio.registrarAlimentacion(
                usuario2,
                LocalDate.now(),
                comida,
                "Comida del segundo usuario");

        try {
            servicio.registrarEntrenamiento(
                    null, "Entrenamiento invalido");

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Error controlado: " + e.getMessage());
        }

        try {
            servicio.registrarEntrenamiento(
                    entrenamiento, "   ");

        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Error controlado: " + e.getMessage());
        }

        System.out.println("\nREGISTROS GUARDADOS.");

        BitacoraService nuevoServicio =
                new BitacoraService("datos/bitacora_prueba.txt");

        List<RegistroBitacora> registros =
                nuevoServicio.obtenerRegistrosUsuario(1);

        System.out.println("\nREGISTROS DEL PRIMER USUARIO");
        System.out.println(
                "Registros recuperados: " + registros.size());

        for (RegistroBitacora registro : registros) {
            System.out.println(
                    "ID registro: " + registro.getIdRegistro()
                    + " | ID usuario: " + registro.getIdUsuario()
                    + " | " + registro.getDescripcion()
                    + " | " + registro.getCalorias() + " kcal");
        }

        List<RegistroBitacora> registrosUsuario2 =
                nuevoServicio.obtenerRegistrosUsuario(2);

        System.out.println("\nREGISTROS DEL SEGUNDO USUARIO");
        System.out.println(
                "Registros recuperados: "
                + registrosUsuario2.size());

        for (RegistroBitacora registro : registrosUsuario2) {
            System.out.println(
                    "ID registro: " + registro.getIdRegistro()
                    + " | ID usuario: " + registro.getIdUsuario()
                    + " | " + registro.getDescripcion()
                    + " | " + registro.getCalorias() + " kcal");
        }

        System.out.println("\nRESUMEN DE DIA SIN ACTIVIDADES");

        System.out.println(
                nuevoServicio.generarResumenDiario(
                        2, LocalDate.now().minusDays(10))
                        .mostrarResumen());

        System.out.println("\n"
                + nuevoServicio.generarResumenDiario(
                        1, LocalDate.now()).mostrarResumen());

        System.out.println("\n"
                + nuevoServicio.generarResumenSemanal(
                        1, LocalDate.now().minusDays(6))
                        .mostrarResumen());

         System.out.println("\n"
                + nuevoServicio.generarResumenDiario(
                        2, LocalDate.now()).mostrarResumen());
    }
}
