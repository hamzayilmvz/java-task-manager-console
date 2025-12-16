import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while (true) {
            System.out.println("1- Add task");
            System.out.println("2- Remove task");
            System.out.println("3- Complete task");
            System.out.println("4- List tasks");
            System.out.println("5- Cancel task");
            System.out.println("0- Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 0:
                    return;
                case 1:
                    System.out.println("Enter task ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter task title: ");
                    String title = scanner.nextLine();
                    manager.addTask(id,title);
                    break;


                case 2:
                    System.out.println("Enter ID to remove:");
                    manager.removeTask(scanner.nextInt());
                    break;

                case 3:
                    System.out.println("Enter ID to complete: ");
                    manager.completeTask(scanner.nextInt());
                    break;

                case 4:
                    manager.listTasks();
                    break;

                case 5:
                    System.out.println("Enter ID to cancel:");
                    manager.cancelTask(scanner.nextInt());
                    break;
                default:
                    System.out.println("Invalid selection.");
                    break;
            }


        }

    }
}
