package taskmanager;

import java.time.LocalDate;
import java.util.List;

public class Task {
    private static int idCounter = loadLastId(); // Cargar el último ID guardado
    private final int id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private String category;
    private Priority priority;
    private boolean completed;

    public Task(String title, String description, LocalDate dueDate, String category, Priority priority) {
        this.id = idCounter++; // Incrementar el ID
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.category = category;
        this.priority = priority;
        this.completed = false;
    }

    // Cargar el último ID desde el archivo de tareas
    private static int loadLastId() {
        List<Task> tasks = TaskData.loadTasksFromFile();
        return tasks.stream().mapToInt(Task::getId).max().orElse(1); // Tomar el ID más alto o iniciar en 1
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markAsCompleted() {
        this.completed = true;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Título: " + title +
                " | Descripción: " + description +
                " | Fecha Límite: " + dueDate +
                " | Categoría: " + category +
                " | Prioridad: " + priority +
                " | Estado: " + (completed ? "Completada" : "Pendiente");
    }
}
