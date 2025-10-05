package taskmanager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class TaskGuiSwing extends JFrame {
    private final TaskManager taskManager;
    private final DefaultListModel<String> listModel;
    private final JList<String> taskList;

    public TaskGuiSwing() {
        taskManager = new TaskManager();
        setTitle("Task Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Elementos de la UI
        JTextField titleField = new JTextField(20);
        JButton addButton = new JButton("Agregar Tarea");
        JButton completeButton = new JButton("Marcar Completada");
        JButton deleteButton = new JButton("Eliminar");

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Panel para la entrada de tareas
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Título:"));
        inputPanel.add(titleField);
        inputPanel.add(addButton);

        // Panel de botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(completeButton);
        buttonPanel.add(deleteButton);

        // Configurar Layout
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Eventos de los botones
        addButton.addActionListener(e -> {
            String title = titleField.getText().trim();
            if (!title.isEmpty()) {
                Task task = new Task(title, "Sin descripción", LocalDate.now().plusDays(3), "General", Priority.MEDIUM);
                taskManager.addTask(task);
                updateTaskList();
                titleField.setText("");
            }
        });

        completeButton.addActionListener(e -> {
            String selected = taskList.getSelectedValue();
            if (selected != null) {
                int id = extractTaskId(selected);
                taskManager.markTaskAsCompleted(id);
                updateTaskList();
            }
        });

        deleteButton.addActionListener(e -> {
            String selected = taskList.getSelectedValue();
            if (selected != null) {
                int id = extractTaskId(selected);
                taskManager.removeTask(id);
                updateTaskList();
            }
        });

        setVisible(true);
    }

    // Actualiza la lista de tareas en la interfaz gráfica
    private void updateTaskList() {
        listModel.clear();
        for (Task task : taskManager.getAllTasks()) {
            listModel.addElement(task.getId() + " - " + task.getTitle() + " [" +
                    (task.isCompleted() ? "Completada" : "Pendiente") + "]");
        }
    }

    // Extrae el ID de la tarea desde el texto mostrado en la lista
    private int extractTaskId(String taskText) {
        return Integer.parseInt(taskText.split(" - ")[0]);
    }
}
