import java.util.ArrayList;
import java.util.Iterator;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(int id,String title) {

        for(Task t : tasks) {
            if(t.getId() == id) {
                System.out.println("Task with this ID already exists.");
                return;
            }
        }
        Task task = new Task(id, title);
        tasks.add(task);

    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                TaskActionResult result = task.complete();
                switch (result){
                    case CANNOT_COMPLETE_CANCELLED:
                        System.out.println("Cancelled task cannot be completed.");
                        break;

                    case ALREADY_COMPLETED:
                        System.out.println("Task is already completed.");
                        break;
                    case SUCCESS:
                        System.out.println("Task completed successfully.");
                        break;
                        default:
                            break;

                }
                return;
            }
        }
        System.out.println("Task not found with ID: " + id);

    }

    public void removeTask(int id) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.getId() == id) {
                iterator.remove();
                System.out.println(" Task removed successfully.ID: "+id);
                return;
            }
        }
        System.out.println("Task not found with ID: "+id);

    }

    public void cancelTask(int id) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.getId() == id) {
                TaskActionResult result2=task.cancel();
                switch (result2) {
                    case CANNOT_CANCEL_COMPLETED:
                        System.out.println("Completed task cannot be cancelled.");
                        break;
                    case ALREADY_CANCELLED:
                        System.out.println("Task is already cancelled.");
                        break;
                        case SUCCESS:
                            System.out.println("Task cancelled successfully.");
                            break;
                            default:
                                break;

                }
                return;
            }
        }
        System.out.println("Task not found with ID: "+id);


    }
}
