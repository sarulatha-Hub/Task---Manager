import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    static ArrayList<Task> taskList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n---- PERSONAL TASK MANAGER ----");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Done");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) addTask();
            else if (choice == 2) viewTasks();
            else if (choice == 3) markTaskDone();
            else if (choice == 4) running = false;
            else System.out.println("Invalid choice!");
        }

        System.out.println("Exiting Task Manager. Bye 👋");
    }

    static void addTask() {
        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Priority (1-High, 2-Medium, 3-Low): ");
        int priority = sc.nextInt();
        sc.nextLine();

        System.out.print("Due Date: ");
        String dueDate = sc.nextLine();

        taskList.add(new Task(title, description, priority, dueDate));
        System.out.println("✅ Task added");
    }

    static void viewTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (int i = 0; i < taskList.size(); i++) {
            System.out.println((i + 1) + ". " + taskList.get(i));
        }
    }

    static void markTaskDone() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks to mark.");
            return;
        }

        viewTasks();

        System.out.print("Enter task number: ");
        int num = sc.nextInt();

        if (num > 0 && num <= taskList.size()) {
            taskList.get(num - 1).markDone();
            System.out.println("🎉 Task marked done");
        } else {
            System.out.println("Invalid number");
        }
    }
}
