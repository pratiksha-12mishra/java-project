package level_4;
// Daily task manager with load/save functionality
import java.io.*;
import java.util.*;
public class task_manager {


    static ArrayList<String> tasks = new ArrayList<>();
    static final String FILE_NAME = "tasks.txt";

    // Add task
    static void addTask(Scanner sc) {
        System.out.print("Enter task: ");
        String task = sc.nextLine();
        tasks.add(task);
        System.out.println("Task added!");
    }

    // View tasks
    static void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
        } else {
            System.out.println("\nYour Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println((i + 1) + ". " + tasks.get(i));
            }
        }
    }

    // Save tasks
    static void saveTasks() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String t : tasks) {
                bw.write(t);
                bw.newLine();
            }
            System.out.println("Tasks saved.");
        } catch (IOException e) {
            System.out.println("Error saving tasks.");
        }
    }

    // Load tasks
    static void loadTasks() {
        tasks.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                tasks.add(line);
            }
            System.out.println("Tasks loaded.");
        } catch (IOException e) {
            System.out.println("No previous tasks found.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        loadTasks();
           while(true){
        System.out.println("\n--- Daily Task Manager ---");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Save Tasks");
        System.out.println("4. Load Tasks");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");

        choice = sc.nextInt();
        sc.nextLine();
        switch (choice) {
            case 1:
                addTask(sc);
                break;
            case 2:
                viewTasks();
                break;
            case 3:
                saveTasks();
                break;
            case 4:
                loadTasks();
                break;
            case 5:
                saveTasks();
                System.out.println("Exiting...");
                return;
            default:
                System.out.println("Invalid choice!");
        }

    }
    }
}