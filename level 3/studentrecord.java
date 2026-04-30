import java.util.*;
import java.io.*;
//  Student record System with file-based persistence
public class studentrecord {
class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

   static String fileName = "students.txt";
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        try {
            FileWriter fw = new FileWriter(fileName, true);

            System.out.print("Enter name: ");
            String name = sc.next();
            int arr[] = new int[3];
            for (int i =0 ; i <3 ; i++){
             System.out.print("enter marks " + (i+1) + ": ");
              arr[i] = sc.nextInt();
            }
            sc.nextLine(); fw.write(name);
             for (int a : arr) fw.write("," + a);
             fw.write("\n");
              fw.close();

        } catch (Exception e) {
            System.out.println("Error saving student.");
        }
    }
    static void viewStudents() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            System.out.println("--- Student Records ---");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Name: " + data[0] + " , Marks: " );
                for(int i = 1 ; i< data.length; i++){
                    System.out.print(data[i] + " ");
                }
            } br.close();

        } catch (Exception e) {
            System.out.println("No data found.");
        }}
   
    static void searchStudent() {
    System.out.print("Enter name to search: ");
    String name = sc.next();

    try {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            if (line.toLowerCase().startsWith(name + ",")) {
                System.out.println("Found: " + line);
                found = true;
                break;
            }
        }

        br.close();

        if (!found) {
            System.out.println("Student not found.");
        }

    } catch (Exception e) {
        System.out.println("Error reading file.");
    }
}
   
static void deleteStudent() {
    System.out.print("Enter name to delete: ");
    String name = sc.next();

    try {
        List<String> lines = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            if (!line.startsWith(name + ",")) {
                lines.add(line);
            } else {
                found = true;
            }
        }
        br.close();

        // Overwrite file with remaining lines
        BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
        for (String l : lines) bw.write(l + "\n");
        bw.close();

        System.out.println(found ? "Student deleted." : "Student not found.");

    } catch (Exception e) {
        System.out.println("Error deleting student.");
    }}

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n 1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    
}
