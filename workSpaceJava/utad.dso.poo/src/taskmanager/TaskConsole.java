package taskmanager;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.time.LocalDate;

public class TaskConsole {
    private final TaskManager taskManager;
    private final Scanner scanner;

    public TaskConsole() {
        this.taskManager = new TaskManager();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option;
        do {
            System.out.println("\n📋 TASK MANAGER 📋");
            System.out.println("1️⃣ Agregar tarea");
            System.out.println("2️⃣ Ver todas las tareas");
            System.out.println("3️⃣ Marcar tarea como completada");
            System.out.println("4️⃣ Eliminar tarea");
            System.out.println("5️⃣ Ver tareas pendientes");
            System.out.println("6️⃣ Filtrar tareas por categoría");
            System.out.println("7️⃣ Salir");
            System.out.print("👉 Elige una opción: ");

            option = scanner.nextInt();
            scanner.nextLine(); // Consumir salto de línea

            switch (option) {
                case 1:
                    addTask();
                    break;
                case 2:
                    listTasks();
                    break;
                case 3:
                    markTaskAsCompleted();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    listPendingTasks();
                    break;
                case 6:
                    filterByCategory();
                    break;
                case 7:
                    System.out.println("👋 ¡Hasta luego!");
                    break;
                default:
                    System.out.println("❌ Opción inválida. Intenta de nuevo.");
            }
        } while (option != 7);
    }

    private void addTask() {
        System.out.print("\n📝 Ingrese el título de la tarea: ");
        String title = scanner.nextLine();

        System.out.print("📄 Ingrese la descripción: ");
        String description = scanner.nextLine();

        // Validar la fecha ingresada
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate dueDate = null;
        
        while (dueDate == null) {
            try {
                System.out.print("📅 Ingrese la fecha límite (YYYY/MM/DD): ");
                String input = scanner.nextLine();
                dueDate = LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Formato incorrecto. Usa YYYY/MM/DD (Ejemplo: 2025/02/02). Intenta de nuevo.");
            }
        }

        System.out.print("📂 Ingrese la categoría: ");
        String category = scanner.nextLine();

        System.out.println("🎚 Prioridad: 1 (Alta), 2 (Media), 3 (Baja)");
        System.out.print("👉 Elige una prioridad: ");
        int priorityOption = scanner.nextInt();
        scanner.nextLine(); // Consumir salto de línea
        Priority priority = (priorityOption == 1) ? Priority.HIGH :
                            (priorityOption == 2) ? Priority.MEDIUM : Priority.LOW;

        Task task = new Task(title, description, dueDate, category, priority);
        taskManager.addTask(task);
        System.out.println("✅ Tarea agregada con éxito.");
    }

    private void listTasks() {
        System.out.println("\n📋 Lista de tareas:");
        for (Task task : taskManager.getAllTasks()) {
            System.out.println(task);
        }
    }

    private void markTaskAsCompleted() {
        System.out.print("\n✔ Ingrese el ID de la tarea a marcar como completada: ");
        int id = scanner.nextInt();
        if (taskManager.markTaskAsCompleted(id)) {
            System.out.println("✅ Tarea marcada como completada.");
        } else {
            System.out.println("❌ No se encontró la tarea.");
        }
    }

    private void deleteTask() {
        System.out.print("\n🗑 Ingrese el ID de la tarea a eliminar: ");
        int id = scanner.nextInt();
        if (taskManager.removeTask(id)) {
            System.out.println("🗑 Tarea eliminada.");
        } else {
            System.out.println("❌ No se encontró la tarea.");
        }
    }

    private void listPendingTasks() {
        System.out.println("\n⏳ Tareas pendientes:");
        for (Task task : taskManager.getPendingTasks()) {
            System.out.println(task);
        }
    }

    private void filterByCategory() {
        System.out.print("\n🔍 Ingrese la categoría para filtrar: ");
        String category = scanner.nextLine();
        System.out.println("\n📂 Tareas en la categoría '" + category + "':");
        for (Task task : taskManager.getTasksByCategory(category)) {
            System.out.println(task);
        }
    }

    public static void main(String[] args) {
        TaskConsole console = new TaskConsole();
        console.start();
    }
}
