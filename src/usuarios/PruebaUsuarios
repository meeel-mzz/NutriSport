package usuarios;

import java.time.LocalDate;

public class PruebaUsuarios {

    public static void main(String[] args) {
 // Crear perfil fisico
        PerfilFisico perfil = new PerfilFisico(
            20,  // Edad
            170, // Estatura en centimetros
            "Moderada",
            "Bajar de peso"
        );

 // Crear usuario
        Usuario usuario = new Usuario(
            1,
            "Carlos",
            "carlos@gmail.com",
            perfil
        );

        // Registrar pesos
        RegistroPeso registro1 = new RegistroPeso(
            80.0,
            LocalDate.of(2026, 12, 1)
        );

        RegistroPeso registro2 = new RegistroPeso(
            78.5,
            LocalDate.of(2026, 12, 7)
        );
usuario.agregarPeso(registro1);
        usuario.agregarPeso(registro2);

        // Mostrar informacion
        usuario.mostrarInformacion();

        System.out.println("Peso actual: "
            + usuario.getHistorialPeso().obtenerUltimoPeso() + " kg");

 System.out.println("Cambio de peso: "
            + usuario.getHistorialPeso().calcularCambioPeso() + " kg");

        System.out.println("IMC: "
            + usuario.getPerfilFisico().calcularIMC(78.5));
    }
} 
