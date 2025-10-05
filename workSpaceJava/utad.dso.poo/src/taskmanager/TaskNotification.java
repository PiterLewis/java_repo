package taskmanager;

public class TaskNotification {
    public static void checkForUpcomingDeadlines(java.util.List<Task> tasks) {
        java.time.LocalDate today = java.time.LocalDate.now();
        
        for (Task task : tasks) {
            java.time.LocalDate dueDate = task.getDueDate();
            long daysRemaining = java.time.temporal.ChronoUnit.DAYS.between(today, dueDate);
            
            if (!task.isCompleted() && daysRemaining >= 0 && daysRemaining <= 2) {
                System.out.println("⏰ Recordatorio: La tarea \"" + task.getTitle() + 
                                   "\" vence en " + daysRemaining + " días.");
            }
        }
    }
}
