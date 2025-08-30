import modelo.*;
import servicio.GestorDeportistas;
import servicio.GestorEntrenadores;
import servicio.CalculadoraEstadisticas;
import servicio.JsonDataManager;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class SistemaComiteOlimpicoApp {
    private static List<Persona> personas = new ArrayList<>();
    private static GestorDeportistas gestorDeportistas = new GestorDeportistas();
    private static GestorEntrenadores gestorEntrenadores = new GestorEntrenadores();
    private static CalculadoraEstadisticas calculadoraEstadisticas = new CalculadoraEstadisticas();
    private static JsonDataManager jsonDataManager = new JsonDataManager();
    private static Scanner scanner = new Scanner(System.in);
    private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    
    // Datos predefinidos
    private static final Deporte[] DEPORTES = {
        new Deporte("Atletismo", "Deporte de pista y campo"),
        new Deporte("Natación", "Deporte acuático"),
        new Deporte("Ciclismo", "Deporte sobre bicicletas"),
        new Deporte("Boxeo", "Deporte de combate"),
        new Deporte("Judo", "Arte marcial"),
        new Deporte("Taekwondo", "Arte marcial coreano"),
        new Deporte("Esgrima", "Deporte de combate con armas")
    };
    
    private static final Disciplina[] DISCIPLINAS = {
        new Disciplina("Carrera 100m", "segundos"),
        new Disciplina("Carrera 400m", "segundos"),
        new Disciplina("Salto largo", "metros"),
        new Disciplina("Lanzamiento de peso", "metros"),
        new Disciplina("Relevos 4x100m", "segundos"),
        new Disciplina("Estilo libre", "segundos"),
        new Disciplina("Estilo espalda", "segundos"),
        new Disciplina("Estilo mariposa", "segundos"),
        new Disciplina("Estilo individual", "segundos"),
        new Disciplina("Ruta", "minutos"),
        new Disciplina("Montaña", "minutos"),
        new Disciplina("Pista", "segundos"),
        new Disciplina("Boxeo olímpico", "puntos"),
        new Disciplina("Judo competition", "puntos"),
        new Disciplina("Taekwondo combate", "puntos"),
        new Disciplina("Espada", "puntos"),
        new Disciplina("Florete", "puntos"),
        new Disciplina("Sable", "puntos")
    };

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN - COMITÉ OLÍMPICO ===");
        
        // CARGAR DATOS AL INICIAR
        personas = jsonDataManager.cargarDatos();
        System.out.println("Sistema iniciado con " + personas.size() + " registros.");
        
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = obtenerOpcion();
            
            switch (opcion) {
                case 1 -> registrarDeportista();
                case 2 -> registrarEntrenador();
                case 3 -> registrarEntrenamiento();
                case 4 -> mostrarEstadisticas();
                case 5 -> mostrarHistorial();
                case 6 -> asignarDeportistaEntrenador();
                case 7 -> mostrarEstadisticasEntrenador();
                case 8 -> generarReporteMensual();
                case 9 -> compararDeportistas();
                case 10 -> mostrarEstadisticasGlobales();
                case 11 -> {
                    jsonDataManager.guardarDatos(personas);
                    System.out.println("Datos guardados exitosamente!");
                }
                case 12 -> {
                    // GUARDAR ANTES DE SALIR
                    jsonDataManager.guardarDatos(personas);
                    System.out.println("Saliendo del sistema...");
                }
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 12);
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar deportista");
        System.out.println("2. Registrar entrenador");
        System.out.println("3. Registrar entrenamiento");
        System.out.println("4. Mostrar estadísticas individuales");
        System.out.println("5. Mostrar historial de entrenamientos");
        System.out.println("6. Asignar deportista a entrenador");
        System.out.println("7. Mostrar estadísticas de entrenador");
        System.out.println("8. Reporte mensual de deportista");
        System.out.println("9. Comparar deportistas");
        System.out.println("10. Mostrar estadísticas globales");
        System.out.println("11. Guardar datos en JSON");
        System.out.println("12. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static int obtenerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        } finally {
            scanner.nextLine();
        }
    }

    private static void registrarDeportista() {
        System.out.println("\n--- REGISTRAR DEPORTISTA ---");
        
        System.out.print("ID: ");
        String id = scanner.nextLine();
        
        if (buscarPersonaPorId(id) != null) {
            System.out.println("Error: Ya existe una persona con este ID.");
            return;
        }
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nacionalidad: ");
        String nacionalidad = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        
        // Seleccionar deporte
        System.out.println("\nSeleccione un deporte:");
        for (int i = 0; i < DEPORTES.length; i++) {
            System.out.println((i + 1) + ". " + DEPORTES[i].getNombre());
        }
        int deporteIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (deporteIndex < 0 || deporteIndex >= DEPORTES.length) {
            System.out.println("Selección no válida.");
            return;
        }
        
        // Seleccionar disciplina
        System.out.println("\nSeleccione una disciplina:");
        for (int i = 0; i < DISCIPLINAS.length; i++) {
            System.out.println((i + 1) + ". " + DISCIPLINAS[i].getNombre());
        }
        int disciplinaIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (disciplinaIndex < 0 || disciplinaIndex >= DISCIPLINAS.length) {
            System.out.println("Selección no válida.");
            return;
        }
        
        System.out.print("Categoría: ");
        String categoria = scanner.nextLine();
        
        Deportista deportista = new Deportista(id, nombre, edad, nacionalidad, email, telefono, 
                                              DEPORTES[deporteIndex], DISCIPLINAS[disciplinaIndex], categoria);
        personas.add(deportista);
        
        System.out.println("✓ Deportista registrado exitosamente.");
    }

    private static void registrarEntrenador() {
        System.out.println("\n--- REGISTRAR ENTRENADOR ---");
        
        System.out.print("ID: ");
        String id = scanner.nextLine();
        
        if (buscarPersonaPorId(id) != null) {
            System.out.println("Error: Ya existe una persona con este ID.");
            return;
        }
        
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nacionalidad: ");
        String nacionalidad = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Licencia: ");
        String licencia = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int añosExperiencia = scanner.nextInt();
        scanner.nextLine();
        
        Entrenador entrenador = new Entrenador(id, nombre, edad, nacionalidad, email, telefono, 
                                              licencia, añosExperiencia);
        
        // Agregar deportes
        System.out.println("\nSeleccione deportes que entrena (separados por coma):");
        for (int i = 0; i < DEPORTES.length; i++) {
            System.out.println((i + 1) + ". " + DEPORTES[i].getNombre());
        }
        String deportesStr = scanner.nextLine();
        String[] deportesIndexes = deportesStr.split(",");
        
        for (String indexStr : deportesIndexes) {
            try {
                int index = Integer.parseInt(indexStr.trim()) - 1;
                if (index >= 0 && index < DEPORTES.length) {
                    entrenador.agregarDeporte(DEPORTES[index]);
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: " + indexStr);
            }
        }
        
        personas.add(entrenador);
        System.out.println("✓ Entrenador registrado exitosamente.");
    }

    private static void registrarEntrenamiento() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.isEmpty()) {
            System.out.println("No hay deportistas registrados.");
            return;
        }
        
        System.out.println("\n--- REGISTRAR ENTRENAMIENTO ---");
        System.out.println("Seleccione un deportista:");
        
        for (int i = 0; i < deportistas.size(); i++) {
            System.out.println((i + 1) + ". " + deportistas.get(i).getNombre());
        }
        
        int seleccion = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion < 0 || seleccion >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        Deportista deportista = deportistas.get(seleccion);
        
        System.out.print("Fecha (yyyy-MM-dd): ");
        String fechaStr = scanner.nextLine();
        
        Date fecha;
        try {
            fecha = sdf.parse(fechaStr);
        } catch (ParseException e) {
            System.out.println("Formato de fecha incorrecto.");
            return;
        }
        
        System.out.print("Tipo de entrenamiento: ");
        String tipo = scanner.nextLine();
        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Observaciones: ");
        String observaciones = scanner.nextLine();
        
        gestorDeportistas.agregarEntrenamiento(deportista, fecha, tipo, valor, observaciones);
        System.out.println("✓ Entrenamiento registrado.");
    }

    private static void mostrarEstadisticas() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.isEmpty()) {
            System.out.println("No hay deportistas.");
            return;
        }
        
        System.out.println("\n--- ESTADÍSTICAS ---");
        mostrarListaDeportistas(deportistas);
        
        int seleccion = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion < 0 || seleccion >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        gestorDeportistas.mostrarEstadisticas(deportistas.get(seleccion));
    }

    private static void mostrarHistorial() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.isEmpty()) {
            System.out.println("No hay deportistas.");
            return;
        }
        
        System.out.println("\n--- HISTORIAL ---");
        mostrarListaDeportistas(deportistas);
        
        int seleccion = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion < 0 || seleccion >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        gestorDeportistas.mostrarHistorialEntrenamientos(deportistas.get(seleccion));
    }

    private static void asignarDeportistaEntrenador() {
        List<Deportista> deportistas = obtenerDeportistas();
        List<Entrenador> entrenadores = obtenerEntrenadores();
        
        if (deportistas.isEmpty() || entrenadores.isEmpty()) {
            System.out.println("No hay suficientes datos.");
            return;
        }
        
        System.out.println("\n--- ASIGNAR DEPORTISTA ---");
        
        System.out.println("Seleccione entrenador:");
        for (int i = 0; i < entrenadores.size(); i++) {
            System.out.println((i + 1) + ". " + entrenadores.get(i).getNombre());
        }
        
        int selEntrenador = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (selEntrenador < 0 || selEntrenador >= entrenadores.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        System.out.println("Seleccione deportista:");
        for (int i = 0; i < deportistas.size(); i++) {
            System.out.println((i + 1) + ". " + deportistas.get(i).getNombre());
        }
        
        int selDeportista = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (selDeportista < 0 || selDeportista >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        Entrenador entrenador = entrenadores.get(selEntrenador);
        Deportista deportista = deportistas.get(selDeportista);
        
        gestorEntrenadores.asignarDeportista(entrenador, deportista);
    }

    private static void mostrarEstadisticasEntrenador() {
        List<Entrenador> entrenadores = obtenerEntrenadores();
        if (entrenadores.isEmpty()) {
            System.out.println("No hay entrenadores.");
            return;
        }
        
        System.out.println("\n--- ESTADÍSTICAS ENTRENADOR ---");
        for (int i = 0; i < entrenadores.size(); i++) {
            System.out.println((i + 1) + ". " + entrenadores.get(i).getNombre());
        }
        
        int seleccion = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion < 0 || seleccion >= entrenadores.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        gestorEntrenadores.mostrarEstadisticasEntrenador(entrenadores.get(seleccion));
    }

    private static void generarReporteMensual() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.isEmpty()) {
            System.out.println("No hay deportistas.");
            return;
        }
        
        System.out.println("\n--- REPORTE MENSUAL ---");
        mostrarListaDeportistas(deportistas);
        
        int seleccion = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion < 0 || seleccion >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        System.out.print("Mes (1-12): ");
        int mes = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Año: ");
        int año = scanner.nextInt();
        scanner.nextLine();
        
        calculadoraEstadisticas.generarReporteMensual(deportistas.get(seleccion), mes, año);
    }

    private static void compararDeportistas() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.size() < 2) {
            System.out.println("Se necesitan al menos 2 deportistas.");
            return;
        }
        
        System.out.println("\n--- COMPARAR DEPORTISTAS ---");
        mostrarListaDeportistas(deportistas);
        
        System.out.println("Seleccione primer deportista:");
        int seleccion1 = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion1 < 0 || seleccion1 >= deportistas.size()) {
            System.out.println("Selección no válida.");
            return;
        }
        
        System.out.println("Seleccione segundo deportista:");
        for (int i = 0; i < deportistas.size(); i++) {
            if (i != seleccion1) {
                System.out.println((i + 1) + ". " + deportistas.get(i).getNombre());
            }
        }
        
        int seleccion2 = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (seleccion2 < 0 || seleccion2 >= deportistas.size() || seleccion2 == seleccion1) {
            System.out.println("Selección no válida.");
            return;
        }
        
        calculadoraEstadisticas.compararDeportistas(deportistas.get(seleccion1), deportistas.get(seleccion2));
    }

    private static void mostrarEstadisticasGlobales() {
        List<Deportista> deportistas = obtenerDeportistas();
        if (deportistas.isEmpty()) {
            System.out.println("No hay deportistas.");
            return;
        }
        
        System.out.println("\n=== ESTADÍSTICAS GLOBALES ===");
        System.out.printf("Total deportistas: %d%n", deportistas.size());
        System.out.printf("Mejor marca global: %.2f%n", 
            calculadoraEstadisticas.calcularMejorMarcaGlobal(deportistas));
        System.out.printf("Promedio global: %.2f%n", 
            calculadoraEstadisticas.calcularPromedioGlobal(deportistas));
        
        Deportista mejor = calculadoraEstadisticas.encontrarDeportistaConMejorRendimiento(deportistas);
        if (mejor != null) {
            System.out.printf("Mejor deportista: %s (%.2f)%n", 
                mejor.getNombre(), mejor.getEstadisticas().getMejorMarca());
        }
    }

    // Métodos auxiliares
    private static List<Deportista> obtenerDeportistas() {
        List<Deportista> deportistas = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof Deportista) {
                deportistas.add((Deportista) persona);
            }
        }
        return deportistas;
    }
    
    private static List<Entrenador> obtenerEntrenadores() {
        List<Entrenador> entrenadores = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof Entrenador) {
                entrenadores.add((Entrenador) persona);
            }
        }
        return entrenadores;
    }
    
    private static Persona buscarPersonaPorId(String id) {
        for (Persona persona : personas) {
            if (persona.getId().equals(id)) {
                return persona;
            }
        }
        return null;
    }
    
    private static void mostrarListaDeportistas(List<Deportista> deportistas) {
        for (int i = 0; i < deportistas.size(); i++) {
            System.out.println((i + 1) + ". " + deportistas.get(i).getNombre());
        }
    }
}