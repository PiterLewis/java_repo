package taskmanager;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;
import java.io.IOException;
import java.util.List;
import com.fasterxml.jackson.core.type.TypeReference;
public class TaskData {
    private static final String FILE_PATH = "data/tasks.json";
    private static final com.fasterxml.jackson.databind.ObjectMapper objectMapper =
            new com.fasterxml.jackson.databind.ObjectMapper().enable(com.fasterxml.jackson.databind.SerializationFeature.INDENT_OUTPUT);

    public static void saveTasksToFile(List<Task> tasks) {
        try {
            objectMapper.writeValue(new File(FILE_PATH), tasks);
            System.out.println("💾 Tareas guardadas correctamente.");
        } catch (IOException e) {
            System.err.println("❌ Error al guardar las tareas: " + e.getMessage());
        }
    }

    public static java.util.List<Task> loadTasksFromFile() {
        try {
            java.io.File file = new java.io.File(FILE_PATH);
            if (!file.exists()) {
                return new java.util.ArrayList<>();
            }
            return objectMapper.readValue(file, objectMapper.getTypeFactory()
                    .constructCollectionType(java.util.List.class, Task.class));
        } catch (java.io.IOException e) {
            System.err.println("❌ Error al cargar las tareas: " + e.getMessage());
            return new java.util.ArrayList<>();
        }
    }
}
