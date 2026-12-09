import bitacora.model.RegistroBitacora;
import bitacora.model.ResumenDiario;
import bitacora.model.ResumenSemanal;
import bitacora.service.BitacoraService;
import entrenamiento.exception.EntrenamientoException;
import entrenamiento.model.Ejercicio;
import entrenamiento.model.EntrenamientoRealizado;
import entrenamiento.model.Rutina;
import entrenamiento.repository.RepositorioEntrenamiento;
import entrenamiento.repository.RepositorioEntrenamientoMemoria;
import entrenamiento.service.ServicioEntrenamiento;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import nutricion.Alimento;
import nutricion.CalculadoraNutricional;
import nutricion.PlanNutricional;
import nutricion.RegistroComida;
import usuarios.HistorialPeso;
import usuarios.PerfilFisico;
import usuarios.RegistroPeso;
import usuarios.Usuario;

public class Main {

    private static Usuario usuarioActual;
    private static PlanNutricional planNutricional;
    private static CalculadoraNutricional calculadora;
    private static List<Alimento> catalogoAlimentos;
    private static RegistroComida comidaDelDia;

    private static RepositorioEntrenamiento repoEntrenamiento;
    private static ServicioEntrenamiento servicioEntrenamiento;
    private static List<Rutina> listaRutinas;

    private static BitacoraService bitacoraService;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            inicializarDatosBase();
        } catch (Exception e) {
            System.out.println("Error al inicializar datos base: " + e.getMessage());
            return;
        }

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n==========================================");
            System.out.println("           SISTEMA NUTRISPORT             ");
            System.out.println("==========================================");
            System.out.println("Usuario activo: " + usuarioActual.getNombre());
            System.out.println("1. Modulo de Usuarios y Perfil Fisico");
            System.out.println("2. Modulo de Nutricion y Alimentos");
            System.out.println("3. Modulo de Entrenamiento y Rutinas");
            System.out.println("4. Modulo de Bitacora y Resumenes");
            System.out.println("5. Salir");
            int opcion = leerEntero(sc, "Selecciona una opcion (1-5): ");

            switch (opcion) {
                case 1:
                    menuUsuarios(sc);
                    break;
                case 2:
                    menuNutricion(sc);
                    break;
                case 3:
                    menuEntrenamiento(sc);
                    break;
                case 4:
                    menuBitacora(sc);
                    break;
                case 5:
                    System.out.println("Cerrando NutriSport. Hasta pronto!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
            }
        }
        sc.close();
    }

    // =========================================================
    // INICIALIZACION DE DATOS BASE PARA TODOS LOS MODULOS
    // =========================================================
    private static void inicializarDatosBase() throws EntrenamientoException {
        // 1. Usuarios
        PerfilFisico perfil = new PerfilFisico(20, 170.0, "Moderada", "Ganar masa muscular");
        usuarioActual = new Usuario(1, "Carlos", "carlos@gmail.com", perfil);
        usuarioActual.agregarPeso(new RegistroPeso(80.0, LocalDate.now().minusDays(7)));
        usuarioActual.agregarPeso(new RegistroPeso(79.2, LocalDate.now()));

        // 2. Nutricion
        calculadora = new CalculadoraNutricional();
        planNutricional = new PlanNutricional(2500.0, 160.0, 280.0, 75.0);
        catalogoAlimentos = new ArrayList<>();
        catalogoAlimentos.add(new Alimento("Pechuga de pollo", 165.0, 31.0, 0.0, 3.6));
        catalogoAlimentos.add(new Alimento("Arroz blanco cocido", 130.0, 2.7, 28.0, 0.3));
        catalogoAlimentos.add(new Alimento("Avena", 389.0, 16.9, 66.3, 6.9));
        comidaDelDia = new RegistroComida();

        // 3. Entrenamiento
        repoEntrenamiento = new RepositorioEntrenamientoMemoria();
        servicioEntrenamiento = new ServicioEntrenamiento(repoEntrenamiento);
        listaRutinas = new ArrayList<>();

        servicioEntrenamiento.registrarEjercicio(1, "Sentadilla", "Pierna");
        servicioEntrenamiento.registrarEjercicio(2, "Press de banca", "Pecho");
        servicioEntrenamiento.registrarEjercicio(3, "Dominadas", "Espalda");

        List<Integer> idsBase = new ArrayList<>();
        idsBase.add(1);
        idsBase.add(2);
        idsBase.add(3);
        Rutina rutinaBase = servicioEntrenamiento.crearRutina(101, "Full Body A", idsBase);
        listaRutinas.add(rutinaBase);

        // 4. Bitacora
        bitacoraService = new BitacoraService("datos/bitacora.txt");
    }

    // =========================================================
    // PARTE 1: MODULO DE USUARIOS
    // =========================================================
    private static void menuUsuarios(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MODULO DE USUARIOS ---");
            System.out.println("1. Ver perfil, peso actual, cambio de peso e IMC");
            System.out.println("2. Registrar nuevo peso");
            System.out.println("3. Ver historial completo de pesos");
            System.out.println("4. Crear / cambiar usuario activo");
            System.out.println("5. Volver al menu principal");
            int op = leerEntero(sc, "Elige una opcion: ");

            switch (op) {
                case 1:
                    usuarioActual.mostrarInformacion();
                    PerfilFisico pf = usuarioActual.getPerfilFisico();
                    System.out.println("Nivel de actividad: " + pf.getNivelActividad());
                    System.out.println("Objetivo: " + pf.getObjetivo());

                    HistorialPeso hist = usuarioActual.getHistorialPeso();
                    double ultimoPeso = hist.obtenerUltimoPeso();
                    System.out.println("Peso actual: " + ultimoPeso + " kg");
                    System.out.println("Cambio de peso: " + String.format("%.2f", hist.calcularCambioPeso()) + " kg");
                    if (ultimoPeso > 0) {
                        System.out.println("IMC actual: " + String.format("%.2f", pf.calcularIMC(ultimoPeso)));
                    }
                    break;

                case 2:
                    double nuevoPeso = leerDouble(sc, "Ingresa el peso en kg: ");
                    if (nuevoPeso <= 0) {
                        System.out.println("El peso debe ser mayor a cero.");
                        break;
                    }
                    LocalDate fechaPeso = leerFecha(sc, "Fecha (AAAA-MM-DD, Enter para hoy): ");
                    usuarioActual.agregarPeso(new RegistroPeso(nuevoPeso, fechaPeso));
                    System.out.println("Peso registrado correctamente.");
                    break;

                case 3:
                    List<RegistroPeso> listaPesos = usuarioActual.getHistorialPeso().obtenerRegistros();
                    if (listaPesos.isEmpty()) {
                        System.out.println("No hay registros de peso.");
                    } else {
                        System.out.println("--- Historial de Peso ---");
                        for (RegistroPeso rp : listaPesos) {
                            rp.mostrarRegistro();
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 4:
                    int id = leerEntero(sc, "ID del nuevo usuario: ");
                    if (id <= 0) {
                        System.out.println("El ID debe ser mayor a cero.");
                        break;
                    }
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine().trim();
                    int edad = leerEntero(sc, "Edad: ");
                    double estatura = leerDouble(sc, "Estatura en cm: ");
                    System.out.print("Nivel de actividad (Baja/Moderada/Alta): ");
                    String nivel = sc.nextLine().trim();
                    System.out.print("Objetivo fisico: ");
                    String objetivo = sc.nextLine().trim();
                    double pesoInicial = leerDouble(sc, "Peso inicial en kg: ");

                    PerfilFisico nuevoPerfil = new PerfilFisico(edad, estatura, nivel, objetivo);
                    usuarioActual = new Usuario(id, nombre, correo, nuevoPerfil);
                    if (pesoInicial > 0) {
                        usuarioActual.agregarPeso(new RegistroPeso(pesoInicial, LocalDate.now()));
                    }
                    System.out.println("Usuario activo actualizado a: " + usuarioActual.getNombre());
                    break;

                case 5:
                    volver = true;
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }

    // =========================================================
    // PARTE 2: MODULO DE NUTRICION
    // =========================================================
    private static void menuNutricion(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MODULO DE NUTRICION ---");
            System.out.println("1. Ver y actualizar Plan Nutricional");
            System.out.println("2. Ver catalogo de alimentos / Agregar nuevo alimento");
            System.out.println("3. Agregar alimento a la comida actual");
            System.out.println("4. Ver comida actual, macros restantes y % de distribucion");
            System.out.println("5. Eliminar un alimento de la comida actual");
            System.out.println("6. Guardar comida actual en la Bitacora");
            System.out.println("7. Volver al menu principal");
            int op = leerEntero(sc, "Elige una opcion: ");

            try {
                switch (op) {
                    case 1:
                        planNutricional.mostrarPlan();
                        System.out.print("Deseas actualizar objetivos? (s/n): ");
                        String resp = sc.nextLine().trim();
                        if (resp.equalsIgnoreCase("s")) {
                            double cal = leerDouble(sc, "Nuevas calorias objetivo: ");
                            double prot = leerDouble(sc, "Nuevas proteinas objetivo (g): ");
                            double carb = leerDouble(sc, "Nuevos carbohidratos objetivo (g): ");
                            double gras = leerDouble(sc, "Nuevas grasas objetivo (g): ");
                            planNutricional.actualizarObjetivos(cal, prot, carb, gras);
                            System.out.println("Plan actualizado con exito.");
                        }
                        break;

                    case 2:
                        System.out.println("\n--- Catalogo de Alimentos (por cada 100g) ---");
                        for (int i = 0; i < catalogoAlimentos.size(); i++) {
                            System.out.println("[" + (i + 1) + "]");
                            catalogoAlimentos.get(i).mostrarInformacion();
                        }
                        System.out.print("Deseas registrar un nuevo alimento al catalogo? (s/n): ");
                        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                            System.out.print("Nombre del alimento: ");
                            String nom = sc.nextLine();
                            double prot = leerDouble(sc, "Proteinas por 100g: ");
                            double carb = leerDouble(sc, "Carbohidratos por 100g: ");
                            double gras = leerDouble(sc, "Grasas por 100g: ");
                            double calEstimadas = calculadora.calcularCalorias(prot, carb, gras);
                            System.out.println("Calorias calculadas por macros: " + String.format("%.2f", calEstimadas) + " kcal");
                            Alimento nuevo = new Alimento(nom, calEstimadas, prot, carb, gras);
                            catalogoAlimentos.add(nuevo);
                            System.out.println("Alimento agregado al catalogo.");
                        }
                        break;

                    case 3:
                        if (catalogoAlimentos.isEmpty()) {
                            System.out.println("No hay alimentos en el catalogo.");
                            break;
                        }
                        for (int i = 0; i < catalogoAlimentos.size(); i++) {
                            System.out.println((i + 1) + ". " + catalogoAlimentos.get(i).getNombre()
                                    + " (" + catalogoAlimentos.get(i).getCalorias() + " kcal / 100g)");
                        }
                        int idx = leerEntero(sc, "Numero de alimento a agregar: ") - 1;
                        if (idx < 0 || idx >= catalogoAlimentos.size()) {
                            System.out.println("Seleccion fuera de rango.");
                            break;
                        }
                        double gramos = leerDouble(sc, "Cantidad consumida en gramos: ");
                        comidaDelDia.agregarAlimento(catalogoAlimentos.get(idx), gramos);
                        System.out.println("Alimento agregado a la comida actual.");
                        break;

                    case 4:
                        if (comidaDelDia.obtenerCantidadAlimentos() == 0) {
                            System.out.println("Aun no has agregado alimentos a la comida actual.");
                            break;
                        }
                        System.out.println("\n--- DETALLE DE COMIDA ACTUAL ---");
                        comidaDelDia.mostrarRegistro();

                        double p = comidaDelDia.calcularProteinas();
                        double c = comidaDelDia.calcularCarbohidratos();
                        double g = comidaDelDia.calcularGrasas();

                        System.out.println("\n--- ANALISIS CON CALCULADORA Y PLAN NUTRICIONAL ---");
                        System.out.println("Calorias por formula de macros: "
                                + String.format("%.2f", calculadora.calcularCalorias(comidaDelDia)) + " kcal");
                        System.out.println("Distribucion energetica -> Proteinas: "
                                + String.format("%.1f", calculadora.calcularPorcentajeProteinas(p, c, g)) + "% | Carbos: "
                                + String.format("%.1f", calculadora.calcularPorcentajeCarbohidratos(p, c, g)) + "% | Grasas: "
                                + String.format("%.1f", calculadora.calcularPorcentajeGrasas(p, c, g)) + "%");
                        System.out.println("Restante del Plan -> Calorias: "
                                + String.format("%.2f", planNutricional.obtenerCaloriasRestantes(comidaDelDia)) + " kcal | Proteinas: "
                                + String.format("%.2f", planNutricional.obtenerProteinasRestantes(comidaDelDia)) + " g | Carbos: "
                                + String.format("%.2f", planNutricional.obtenerCarbohidratosRestantes(comidaDelDia)) + " g | Grasas: "
                                + String.format("%.2f", planNutricional.obtenerGrasasRestantes(comidaDelDia)) + " g");
                        break;

                    case 5:
                        if (comidaDelDia.obtenerCantidadAlimentos() == 0) {
                            System.out.println("No hay alimentos para eliminar.");
                            break;
                        }
                        comidaDelDia.mostrarRegistro();
                        int eliminarIdx = leerEntero(sc, "Numero de alimento a quitar: ") - 1;
                        Alimento quitado = comidaDelDia.obtenerAlimento(eliminarIdx);
                        double grQuitados = comidaDelDia.obtenerCantidadGramos(eliminarIdx);
                        comidaDelDia.eliminarAlimento(eliminarIdx);
                        System.out.println("Se elimino: " + quitado.getNombre() + " (" + grQuitados + " g)");
                        break;

                    case 6:
                        if (comidaDelDia.obtenerCantidadAlimentos() == 0) {
                            System.out.println("Agrega al menos un alimento antes de guardar en bitacora.");
                            break;
                        }
                        System.out.print("Descripcion de la comida (ej. Desayuno / Comida post-entreno): ");
                        String descComida = sc.nextLine();
                        LocalDate fechaComida = leerFecha(sc, "Fecha (AAAA-MM-DD, Enter para hoy): ");
                        bitacoraService.registrarAlimentacion(usuarioActual, fechaComida, comidaDelDia, descComida);
                        comidaDelDia = new RegistroComida();
                        System.out.println("Comida guardada en la bitacora y registro actual reiniciado!");
                        break;

                    case 7:
                        volver = true;
                        break;

                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException | IllegalStateException e) {
                System.out.println("Error controlado en Nutricion: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // PARTE 3: MODULO DE ENTRENAMIENTO
    // =========================================================
    private static void menuEntrenamiento(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MODULO DE ENTRENAMIENTO ---");
            System.out.println("1. Ver catalogo de ejercicios");
            System.out.println("2. Registrar nuevo ejercicio");
            System.out.println("3. Ver rutinas disponibles / Crear nueva rutina");
            System.out.println("4. Registrar sesion de entrenamiento con series (y guardar en Bitacora)");
            System.out.println("5. Ver seguimiento y volumen acumulado del usuario");
            System.out.println("6. Volver al menu principal");
            int op = leerEntero(sc, "Elige una opcion: ");

            try {
                switch (op) {
                    case 1:
                        List<Ejercicio> listaEj = repoEntrenamiento.listarEjercicios();
                        if (listaEj.isEmpty()) {
                            System.out.println("No hay ejercicios registrados.");
                        } else {
                            System.out.println("--- Ejercicios Disponibles ---");
                            for (Ejercicio e : listaEj) {
                                e.mostrarEjercicio();
                            }
                        }
                        break;

                    case 2:
                        int idEj = leerEntero(sc, "ID del nuevo ejercicio: ");
                        System.out.print("Nombre del ejercicio: ");
                        String nomEj = sc.nextLine();
                        System.out.print("Grupo muscular: ");
                        String grupo = sc.nextLine();
                        Ejercicio creado = servicioEntrenamiento.registrarEjercicio(idEj, nomEj, grupo);
                        System.out.println("Ejercicio registrado con exito:");
                        creado.mostrarEjercicio();
                        break;

                    case 3:
                        System.out.println("\n--- Rutinas Registradas ---");
                        for (Rutina r : listaRutinas) {
                            System.out.println("ID Rutina: " + r.getId());
                            r.mostrarRutina();
                        }
                        System.out.print("Deseas crear una nueva rutina? (s/n): ");
                        if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                            int idRut = leerEntero(sc, "ID de la nueva rutina: ");
                            System.out.print("Nombre de la rutina: ");
                            String nomRut = sc.nextLine();

                            System.out.println("Ejercicios disponibles:");
                            for (Ejercicio e : repoEntrenamiento.listarEjercicios()) {
                                e.mostrarEjercicio();
                            }

                            List<Integer> idsSeleccionados = new ArrayList<>();
                            boolean agregando = true;
                            while (agregando) {
                                int idSel = leerEntero(sc, "Ingresa ID de ejercicio para agregar (0 para terminar): ");
                                if (idSel == 0) {
                                    agregando = false;
                                } else {
                                    idsSeleccionados.add(idSel);
                                }
                            }

                            Rutina nuevaRutina = servicioEntrenamiento.crearRutina(idRut, nomRut, idsSeleccionados);
                            listaRutinas.add(nuevaRutina);
                            System.out.println("Rutina creada correctamente:");
                            nuevaRutina.mostrarRutina();
                        }
                        break;

                    case 4:
                        System.out.println("Rutinas disponibles:");
                        for (Rutina r : listaRutinas) {
                            System.out.println("ID: " + r.getId() + " -> " + r.getNombre());
                        }
                        int idSesion = leerEntero(sc, "ID para esta sesion de entrenamiento (ej. 1001): ");
                        int idRutinaElegida = leerEntero(sc, "ID de la rutina a realizar: ");
                        LocalDate fechaSesion = leerFecha(sc, "Fecha (AAAA-MM-DD, Enter para hoy): ");

                        EntrenamientoRealizado sesion = servicioEntrenamiento.iniciarEntrenamiento(
                                idSesion, usuarioActual, idRutinaElegida, fechaSesion
                        );

                        System.out.println("\nEjercicios dentro de la rutina '" + sesion.getRutina().getNombre() + "':");
                        for (Ejercicio ejRut : sesion.getRutina().getEjercicios()) {
                            ejRut.mostrarEjercicio();
                        }

                        boolean capturandoSeries = true;
                        while (capturandoSeries) {
                            int idEjSerie = leerEntero(sc, "ID del ejercicio realizado (0 para terminar series): ");
                            if (idEjSerie == 0) {
                                capturandoSeries = false;
                            } else {
                                int reps = leerEntero(sc, "Repeticiones: ");
                                double pesoKg = leerDouble(sc, "Peso en kg (0 si es peso corporal): ");
                                try {
                                    servicioEntrenamiento.registrarSerie(sesion, idEjSerie, reps, pesoKg);
                                    System.out.println("Serie agregada correctamente.");
                                } catch (EntrenamientoException ex) {
                                    System.out.println("Aviso de validacion: " + ex.getMessage());
                                }
                            }
                        }

                        servicioEntrenamiento.guardarEntrenamiento(sesion);
                        System.out.println("\nEntrenamiento guardado en memoria:");
                        sesion.mostrarResumen();

                        bitacoraService.registrarEntrenamiento(
                                sesion, "Sesion de rutina " + sesion.getRutina().getNombre()
                        );
                        System.out.println("Entrenamiento registrado tambien en el archivo de Bitacora!");
                        break;

                    case 5:
                        List<EntrenamientoRealizado> seguimiento = servicioEntrenamiento.obtenerSeguimiento(usuarioActual);
                        if (seguimiento.isEmpty()) {
                            System.out.println("El usuario aun no tiene entrenamientos registrados.");
                        } else {
                            System.out.println("\n--- SEGUIMIENTO DE ACTIVIDAD FISICA ---");
                            for (EntrenamientoRealizado er : seguimiento) {
                                er.mostrarResumen();
                                System.out.println("---------------------------------------");
                            }
                            double volAcumulado = servicioEntrenamiento.calcularVolumenAcumulado(usuarioActual);
                            System.out.println("Volumen total acumulado del usuario: " + volAcumulado + " kg");
                        }
                        break;

                    case 6:
                        volver = true;
                        break;

                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (EntrenamientoException | IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error controlado en Entrenamiento: " + e.getMessage());
            }
        }
    }

    // =========================================================
    // PARTE 4: MODULO DE BITACORA Y RESUMENES
    // =========================================================
    private static void menuBitacora(Scanner sc) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- MODULO DE BITACORA Y RESUMENES ---");
            System.out.println("1. Ver todos los registros de bitacora del usuario activo");
            System.out.println("2. Consultar Resumen Diario");
            System.out.println("3. Consultar Resumen Semanal");
            System.out.println("4. Ver total general de registros en archivo (todos los usuarios)");
            System.out.println("5. Volver al menu principal");
            int op = leerEntero(sc, "Elige una opcion: ");

            try {
                switch (op) {
                    case 1:
                        List<RegistroBitacora> registrosUsuario =
                                bitacoraService.obtenerRegistrosUsuario(usuarioActual.getId());
                        if (registrosUsuario.isEmpty()) {
                            System.out.println("No hay registros en la bitacora para " + usuarioActual.getNombre());
                        } else {
                            for (RegistroBitacora rb : registrosUsuario) {
                                imprimirRegistroBitacora(rb);
                            }
                        }
                        break;

                    case 2:
                        LocalDate fechaDia = leerFecha(sc, "Fecha a consultar (AAAA-MM-DD, Enter para hoy): ");
                        ResumenDiario diario = bitacoraService.generarResumenDiario(usuarioActual.getId(), fechaDia);
                        System.out.println("\n" + diario.mostrarResumen());
                        break;

                    case 3:
                        LocalDate inicioSem = leerFecha(sc, "Fecha de inicio de semana (AAAA-MM-DD, Enter para hace 6 dias): ");
                        if (inicioSem.equals(LocalDate.now())) {
                            // Si dio Enter, mostramos los ultimos 7 dias hasta hoy para mayor comodidad
                            System.out.print("Usar los ultimos 7 dias contando hoy? (s/n): ");
                            if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                                inicioSem = LocalDate.now().minusDays(6);
                            }
                        }
                        ResumenSemanal semanal = bitacoraService.generarResumenSemanal(usuarioActual.getId(), inicioSem);
                        System.out.println("\n" + semanal.mostrarResumen());
                        break;

                    case 4:
                        List<RegistroBitacora> todos = bitacoraService.obtenerTodosLosRegistros();
                        System.out.println("Total de registros guardados en datos/bitacora.txt: " + todos.size());
                        for (RegistroBitacora rb : todos) {
                            imprimirRegistroBitacora(rb);
                        }
                        break;

                    case 5:
                        volver = true;
                        break;

                    default:
                        System.out.println("Opcion invalida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error controlado en Bitacora: " + e.getMessage());
            }
        }
    }

    private static void imprimirRegistroBitacora(RegistroBitacora r) {
        System.out.println("[" + r.getIdRegistro() + "] " + r.getFecha()
                + " | Tipo: " + r.getTipo()
                + " | Usuario ID: " + r.getIdUsuario()
                + " | " + r.getDescripcion());
        if (RegistroBitacora.ALIMENTACION.equals(r.getTipo())) {
            System.out.println("    Calorias: " + String.format("%.2f", r.getCalorias())
                    + " kcal | P: " + String.format("%.1f", r.getProteinas())
                    + "g | C: " + String.format("%.1f", r.getCarbohidratos())
                    + "g | G: " + String.format("%.1f", r.getGrasas()) + "g");
        } else {
            System.out.println("    Volumen entrenamiento: " + String.format("%.2f", r.getVolumenEntrenamiento()) + " kg");
        }
    }

    // =========================================================
    // UTILIDADES DE LECTURA SEGURA CON SCANNER
    // =========================================================
    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingresa un numero entero.");
            }
        }
    }

    private static double leerDouble(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingresa un numero valido (ej. 80.5).");
            }
        }
    }

    private static LocalDate leerFecha(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            if (entrada.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Formato invalido. Usa AAAA-MM-DD (ejemplo: 2026-12-09) o presiona Enter.");
            }
        }
    }
}