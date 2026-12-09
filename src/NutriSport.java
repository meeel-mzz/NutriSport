
import usuarios.*;
import nutricion.*;
import entrenamiento.model.*;
import entrenamiento.repository.*;
import entrenamiento.service.*;
import entrenamiento.exception.*;
import bitacora.model.*;
import bitacora.service.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NutriSport {

    private Scanner entrada = new Scanner(System.in);

    private List<Usuario> usuarios = new ArrayList<>();
    private List<Rutina> rutinas = new ArrayList<>();

    private RepositorioEntrenamiento repositorio =
            new RepositorioEntrenamientoMemoria();

    private ServicioEntrenamiento servicioEntrenamiento;
    private BitacoraService bitacora = new BitacoraService();

    private int siguienteIdUsuario = 1;
    private int siguienteIdEjercicio = 1;
    private int siguienteIdRutina = 1;
    private int siguienteIdEntrenamiento = 1;

    public NutriSport() throws EntrenamientoException {

        servicioEntrenamiento =
                new ServicioEntrenamiento(repositorio);

        // Evitar reutilizar IDs de usuarios que ya tienen
        // registros guardados en la bitácora.
        for (RegistroBitacora r :
                bitacora.obtenerTodosLosRegistros()) {

            if (r.getIdUsuario() >= siguienteIdUsuario) {
                siguienteIdUsuario = r.getIdUsuario() + 1;
            }
        }
    }

    public static void main(String[] args) throws Exception {

        NutriSport aplicacion = new NutriSport();
        aplicacion.iniciar();
    }

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println("          NUTRISPORT");
            System.out.println("================================");
            System.out.println("1. Usuarios y perfiles");
            System.out.println("2. Nutricion");
            System.out.println("3. Entrenamiento");
            System.out.println("4. Bitacora y seguimiento");
            System.out.println("5. Salir");
            System.out.println("================================");

            opcion = leerInt("Selecciona una opcion: ");

            try {
                switch (opcion) {

                    case 1:
                        menuUsuarios();
                        break;

                    case 2:
                        menuNutricion();
                        break;

                    case 3:
                        menuEntrenamiento();
                        break;

                    case 4:
                        menuBitacora();
                        break;

                    case 5:
                        System.out.println("Gracias por utilizar NutriSport.");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 5);
    }

    // ==============================
    // MODULO DE USUARIOS
    // ==============================

    private void menuUsuarios() {

        System.out.println("\n--- USUARIOS Y PERFILES ---");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Consultar usuarios");

        int opcion = leerInt("Selecciona una opcion: ");

        if (opcion == 1) {
            registrarUsuario();
        } else if (opcion == 2) {
            mostrarUsuarios();
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    private void registrarUsuario() {

        System.out.println("\n--- REGISTRO DE USUARIO ---");

        String nombre = leerTexto("Nombre: ");
        String correo = leerTexto("Correo: ");
        int edad = leerInt("Edad: ");
        double estatura = leerDouble("Estatura en cm: ");

        String actividad =
                leerTexto("Nivel de actividad: ");

        String objetivo =
                leerTexto("Objetivo: ");

        double peso = leerDouble("Peso actual en kg: ");

        PerfilFisico perfil = new PerfilFisico(
                edad, estatura, actividad, objetivo);

        Usuario usuario = new Usuario(
                siguienteIdUsuario,
                nombre,
                correo,
                perfil);

        usuario.agregarPeso(
                new RegistroPeso(peso, LocalDate.now()));

        usuarios.add(usuario);
        siguienteIdUsuario++;

        System.out.println("\nUsuario registrado correctamente.");

        usuario.mostrarInformacion();

        System.out.printf("IMC: %.2f%n",
                perfil.calcularIMC(peso));
    }

    private void mostrarUsuarios() {

        System.out.println("\n--- USUARIOS REGISTRADOS ---");

        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        for (Usuario usuario : usuarios) {
            usuario.mostrarInformacion();

            System.out.println("Peso actual: "
                    + usuario.getHistorialPeso()
                    .obtenerUltimoPeso() + " kg");

            System.out.println("--------------------------");
        }
    }

    private Usuario seleccionarUsuario() {

        if (usuarios.isEmpty()) {
            System.out.println("Primero debes registrar un usuario.");
            return null;
        }

        mostrarUsuarios();

        int id = leerInt("Ingresa el ID del usuario: ");

        for (Usuario usuario : usuarios) {
            if (usuario.getId() == id) {
                return usuario;
            }
        }

        System.out.println("Usuario no encontrado.");
        return null;
    }

    // ==============================
    // MODULO DE NUTRICION
    // ==============================

    private void menuNutricion() {

        System.out.println("\n--- MODULO DE NUTRICION ---");

        Usuario usuario = seleccionarUsuario();

        if (usuario == null) {
            return;
        }

        RegistroComida comida = new RegistroComida();

        String continuar;

        do {
            System.out.println("\n--- AGREGAR ALIMENTO ---");

            String nombre = leerTexto("Nombre del alimento: ");

            System.out.println("Valores nutricionales por cada 100 g:");

            double calorias = leerDouble("Calorias: ");
            double proteinas = leerDouble("Proteinas: ");
            double carbohidratos = leerDouble("Carbohidratos: ");
            double grasas = leerDouble("Grasas: ");

            double gramos = leerDouble("Cantidad consumida en gramos: ");

            Alimento alimento = new Alimento(
                    nombre,
                    calorias,
                    proteinas,
                    carbohidratos,
                    grasas);

            comida.agregarAlimento(alimento, gramos);

            System.out.println("Alimento agregado correctamente.");

            continuar = leerTexto("Agregar otro alimento? (s/n): ");

        } while (continuar.equalsIgnoreCase("s"));

        System.out.println("\n--- RESULTADO NUTRICIONAL ---");

        comida.mostrarRegistro();

        CalculadoraNutricional calculadora =
                new CalculadoraNutricional();

        System.out.printf("Calorias calculadas por macros: %.2f kcal%n",
                calculadora.calcularCalorias(comida));

        System.out.printf("Porcentaje de proteinas: %.2f%%%n",
                calculadora.calcularPorcentajeProteinas(
                        comida.calcularProteinas(),
                        comida.calcularCarbohidratos(),
                        comida.calcularGrasas()));

        System.out.printf("Porcentaje de carbohidratos: %.2f%%%n",
                calculadora.calcularPorcentajeCarbohidratos(
                        comida.calcularProteinas(),
                        comida.calcularCarbohidratos(),
                        comida.calcularGrasas()));

        System.out.printf("Porcentaje de grasas: %.2f%%%n",
                calculadora.calcularPorcentajeGrasas(
                        comida.calcularProteinas(),
                        comida.calcularCarbohidratos(),
                        comida.calcularGrasas()));

        String descripcion =
                leerTexto("\nDescripcion de la comida: ");

        bitacora.registrarAlimentacion(
                usuario,
                LocalDate.now(),
                comida,
                descripcion);

        System.out.println("Comida registrada en la bitacora.");
    }

    // ==============================
    // MODULO DE ENTRENAMIENTO
    // ==============================

    private void menuEntrenamiento() {

        int opcion;

        do {
            System.out.println("\n--- MODULO DE ENTRENAMIENTO ---");
            System.out.println("1. Registrar ejercicio");
            System.out.println("2. Crear rutina");
            System.out.println("3. Registrar entrenamiento");
            System.out.println("4. Regresar");

            opcion = leerInt("Selecciona una opcion: ");

            try {
                switch (opcion) {

                    case 1:
                        registrarEjercicio();
                        break;

                    case 2:
                        crearRutina();
                        break;

                    case 3:
                        registrarEntrenamiento();
                        break;

                    case 4:
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 4);
    }

    private void registrarEjercicio()
            throws EntrenamientoException {

        System.out.println("\n--- REGISTRAR EJERCICIO ---");

        String nombre = leerTexto("Nombre del ejercicio: ");

        String grupo =
                leerTexto("Grupo muscular: ");

        Ejercicio ejercicio =
                servicioEntrenamiento.registrarEjercicio(
                        siguienteIdEjercicio,
                        nombre,
                        grupo);

        siguienteIdEjercicio++;

        ejercicio.mostrarEjercicio();

        System.out.println("Ejercicio registrado correctamente.");
    }

    private void crearRutina()
            throws EntrenamientoException {

        List<Ejercicio> ejercicios =
                repositorio.listarEjercicios();

        if (ejercicios.isEmpty()) {
            System.out.println("Primero registra ejercicios.");
            return;
        }

        System.out.println("\n--- EJERCICIOS DISPONIBLES ---");

        for (Ejercicio ejercicio : ejercicios) {
            ejercicio.mostrarEjercicio();
        }

        String nombre = leerTexto("Nombre de la rutina: ");

        List<Integer> ids = new ArrayList<>();

        System.out.println(
                "Ingresa los IDs de los ejercicios. Escribe 0 para terminar.");

        int id;

        do {
            id = leerInt("ID del ejercicio: ");

            if (id != 0) {
                ids.add(id);
            }

        } while (id != 0);

        Rutina rutina = servicioEntrenamiento.crearRutina(
                siguienteIdRutina,
                nombre,
                ids);

        rutinas.add(rutina);
        siguienteIdRutina++;

        System.out.println("Rutina creada correctamente.");
        rutina.mostrarRutina();
    }

    private void registrarEntrenamiento()
            throws Exception {

        Usuario usuario = seleccionarUsuario();

        if (usuario == null) {
            return;
        }

        if (rutinas.isEmpty()) {
            System.out.println("Primero debes crear una rutina.");
            return;
        }

        System.out.println("\n--- RUTINAS DISPONIBLES ---");

        for (Rutina rutina : rutinas) {
            System.out.println(
                    rutina.getId() + " - " + rutina.getNombre());
        }

        int idRutina = leerInt("Selecciona el ID de la rutina: ");

        Rutina rutinaSeleccionada = null;

        for (Rutina rutina : rutinas) {
            if (rutina.getId() == idRutina) {
                rutinaSeleccionada = rutina;
                break;
            }
        }

        if (rutinaSeleccionada == null) {
            System.out.println("Rutina no encontrada.");
            return;
        }

        EntrenamientoRealizado entrenamiento =
                servicioEntrenamiento.iniciarEntrenamiento(
                        siguienteIdEntrenamiento,
                        usuario,
                        idRutina,
                        LocalDate.now());

        System.out.println("\n--- REGISTRO DE SERIES ---");

        for (Ejercicio ejercicio :
                rutinaSeleccionada.getEjercicios()) {

            System.out.println("\nEjercicio: "
                    + ejercicio.getNombre());

            int numeroSeries =
                    leerInt("Numero de series: ");

            for (int i = 1; i <= numeroSeries; i++) {

                System.out.println("Serie " + i);

                int repeticiones =
                        leerInt("Repeticiones: ");

                double peso =
                        leerDouble("Peso utilizado en kg: ");

                servicioEntrenamiento.registrarSerie(
                        entrenamiento,
                        ejercicio.getId(),
                        repeticiones,
                        peso);
            }
        }

        servicioEntrenamiento.guardarEntrenamiento(
                entrenamiento);

        siguienteIdEntrenamiento++;

        System.out.println("\n--- RESUMEN DEL ENTRENAMIENTO ---");

        entrenamiento.mostrarResumen();

        bitacora.registrarEntrenamiento(
                entrenamiento,
                "Entrenamiento: " + rutinaSeleccionada.getNombre());

        System.out.println("Entrenamiento agregado a la bitacora.");
    }

    // ==============================
    // MODULO DE BITACORA
    // ==============================

    private void menuBitacora() {

        System.out.println("\n--- BITACORA Y SEGUIMIENTO ---");

        Usuario usuario = seleccionarUsuario();

        if (usuario == null) {
            return;
        }

        List<RegistroBitacora> registros =
                bitacora.obtenerRegistrosUsuario(
                        usuario.getId());

        if (registros.isEmpty()) {
            System.out.println("El usuario no tiene registros.");
            return;
        }

        double calorias = 0;
        double proteinas = 0;
        double carbohidratos = 0;
        double grasas = 0;
        double volumen = 0;

        System.out.println("\n--- HISTORIAL DE ACTIVIDADES ---");

        for (RegistroBitacora r : registros) {

            System.out.println("\nRegistro #" + r.getIdRegistro());
            System.out.println("Fecha: " + r.getFecha());
            System.out.println("Tipo: " + r.getTipo());
            System.out.println("Descripcion: " + r.getDescripcion());

            System.out.println("Calorias: " + r.getCalorias() + " kcal");
            System.out.println("Proteinas: " + r.getProteinas() + " g");
            System.out.println("Carbohidratos: "
                    + r.getCarbohidratos() + " g");
            System.out.println("Grasas: " + r.getGrasas() + " g");
            System.out.println("Volumen: "
                    + r.getVolumenEntrenamiento() + " kg");

            calorias += r.getCalorias();
            proteinas += r.getProteinas();
            carbohidratos += r.getCarbohidratos();
            grasas += r.getGrasas();
            volumen += r.getVolumenEntrenamiento();
        }

        System.out.println("\n--- RESUMEN ACUMULADO ---");

        System.out.printf("Calorias registradas: %.2f kcal%n", calorias);
        System.out.printf("Proteinas: %.2f g%n", proteinas);
        System.out.printf("Carbohidratos: %.2f g%n", carbohidratos);
        System.out.printf("Grasas: %.2f g%n", grasas);
        System.out.printf("Volumen de entrenamiento: %.2f kg%n", volumen);

        LocalDate hoy = LocalDate.now();

        List<RegistroBitacora> registrosHoy =
                bitacora.obtenerRegistrosPorFecha(
                        usuario.getId(), hoy);

        System.out.println("\nRegistros de hoy (" + hoy + "): "
                + registrosHoy.size());
    }

    // ==============================
    // METODOS DE ENTRADA
    // ==============================

    private String leerTexto(String mensaje) {

        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private int leerInt(String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entrada.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero entero valido.");
            }
        }
    }

    private double leerDouble(String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);

                return Double.parseDouble(
                        entrada.nextLine().trim().replace(',', '.'));

            } catch (NumberFormatException e) {
                System.out.println("Ingresa un numero valido.");
            }
        }
    }
}
