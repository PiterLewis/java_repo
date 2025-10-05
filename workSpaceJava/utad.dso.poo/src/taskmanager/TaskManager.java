package taskmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class TaskManager {
    private final List<Task> tasks; // Lista donde se almacenarán las tareas

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
        TaskData.saveTasksToFile(tasks); // Guardar después de agregar
        System.out.println("✅ Tarea agregada: " + task.getTitle());
    }

    public boolean removeTask(int id) {
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            TaskData.saveTasksToFile(tasks); // Guardar después de eliminar
        }
        return removed;
    }

    public boolean markTaskAsCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.markAsCompleted();
                TaskData.saveTasksToFile(tasks); // Guardar después de completar
                return true;
            }
        }
        return false;
    }


    
    public boolean updateTask(int id, Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.set(i, updatedTask);
                return true;
            }
        }
        return false;
    }


    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }


    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks); // Retorna una copia para evitar modificaciones externas
    }


    public List<Task> getTasksByCategory(String category) {
        return tasks.stream()
                .filter(task -> task.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }


    public List<Task> getTasksByPriority(Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }


    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }

    
}
