
package bitacora;

import bitacora.model.RegistroBitacora;
import bitacora.service.BitacoraService;
import nutricion.Alimento;
import nutricion.RegistroComida;
import usuarios.PerfilFisico;
import usuarios.Usuario;

import java.time.LocalDate;
import java.util.List;

public class PruebaBitacora {

    public static void main(String[] args) {

        PerfilFisico perfil = new PerfilFisico(
                20, 1.70, "MODERADO", "MANTENER PESO");

        Usuario usuario = new Usuario(
                1, "Usuario Prueba",
                "prueba@nutrisport.com", perfil);

        RegistroComida comida = new RegistroComida();

        Alimento alimento = new Alimento(
                "Avena", 389, 16.9, 66.3, 6.9);

        comida.agregarAlimento(alimento, 100);

        BitacoraService servicio = new BitacoraService();

        servicio.registrarAlimentacion(
                usuario,
                LocalDate.now(),
                comida,
                "Desayuno de prueba");

        System.out.println("Registro guardado.");

        BitacoraService nuevoServicio = new BitacoraService();

        List<RegistroBitacora> registros =
                nuevoServicio.obtenerRegistrosUsuario(1);

        System.out.println("Registros recuperados: "
                + registros.size());

        for (RegistroBitacora registro : registros) {
            System.out.println(
                    registro.getIdRegistro() + " - "
                    + registro.getDescripcion() + " - "
                    + registro.getCalorias() + " kcal");
        }

             System.out.println("\n" +
             nuevoServicio.generarResumenDiario(
                1, LocalDate.now()).mostrarResumen());

             System.out.println("\n" +
             nuevoServicio.generarResumenSemanal(
                1, LocalDate.now().minusDays(6)).mostrarResumen());
    }
}
