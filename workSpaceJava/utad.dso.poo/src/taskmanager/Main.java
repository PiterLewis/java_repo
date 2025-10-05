package taskmanager;

import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🌟 BIENVENIDO AL TASK MANAGER 🌟");
        System.out.println("Seleccione el modo de ejecución:");
        System.out.println("1️⃣ Modo Consola (CLI)");
        System.out.println("2️⃣ Modo Gráfico (GUI)");
        System.out.print("👉 Ingrese su elección: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        if (choice == 1) {
            System.out.println("\n🔵 Iniciando en Modo Consola...");
            TaskConsole console = new TaskConsole();
            console.start();
        } else if (choice == 2) {
            System.out.println("\n🟢 Iniciando en Modo Gráfico...");
            SwingUtilities.invokeLater(() -> new TaskGuiSwing());
        } else {
            System.out.println("❌ Opción inválida. Saliendo...");
        }

        scanner.close();
    }
}
