import java.io.*;
import java.util.*;

public class ToDoListApp {

    private static final String FILE_NAME = "tasks.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the To-Do List Application");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addTask(sc);
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markTaskDone(sc);
                    break;
                case 4:
                    deleteTask(sc);
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addTask(Scanner sc) {
        System.out.print("Enter new task: ");
        String task = sc.nextLine();

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("[ ] " + task + "\n");
            System.out.println("Task added successfully.");
        } catch (IOException e) {
            System.out.println("Error adding task: " + e.getMessage());
        }
    }

    private static void viewTasks() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int count = 1;
            System.out.println("\nYour Tasks:");
            while ((line = reader.readLine()) != null) {
                System.out.println(count++ + ". " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No tasks found. Add a new one first.");
        } catch (IOException e) {
            System.out.println("Error reading tasks: " + e.getMessage());
        }
    }

    private static void markTaskDone(Scanner sc) {
        List<String> tasks = readTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        viewTasks();
        System.out.print("Enter the task number to mark as done: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > tasks.size()) {
            System.out.println("Invalid task number.");
            return;
        }

        String task = tasks.get(num - 1);
        if (task.startsWith("[x]")) {
            System.out.println("Task is already marked as done.");
        } else {
            tasks.set(num - 1, task.replace("[ ]", "[x]"));
            writeTasks(tasks);
            System.out.println("Task marked as done.");
        }
    }

    private static void deleteTask(Scanner sc) {
        List<String> tasks = readTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks to delete.");
            return;
        }

        viewTasks();
        System.out.print("Enter the task number to delete: ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num < 1 || num > tasks.size()) {
            System.out.println("Invalid task number.");
            return;
        }

        tasks.remove(num - 1);
        writeTasks(tasks);
        System.out.println("Task deleted successfully.");
    }

    private static List<String> readTasks() {
        List<String> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(line);
            }
        } catch (IOException ignored) {
        }
        return tasks;
    }

    private static void writeTasks(List<String> tasks) {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (String task : tasks) {
                writer.write(task + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
