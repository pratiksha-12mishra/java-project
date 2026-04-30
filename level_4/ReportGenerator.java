import java.util.*;
// student report generator with formatted ouput

class Student {
    String name;
    int roll;
    double[] marks;
    double total;
    double avg;
    char grade;

    Student(String name, int roll, double[] marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;

        total = calculateTotal(marks);       // calculate total
        avg = calculateAverage(total, marks.length); // calculate average
        grade = calculateGrade(avg);         // calculate grade
    }

    // Function to calculate total
    static double calculateTotal(double[] marks) {
        double sum = 0;
        for (double m : marks) sum += m;
        return sum;
    }

    // Function to calculate average
    static double calculateAverage(double total, int n) {
        return total / n;
    }

    // Function to calculate grade
    static char calculateGrade(double avg) {
        if (avg >= 90) return 'A';
        else if (avg >= 75) return 'B';
        else if (avg >= 60) return 'C';
        else if (avg >= 50) return 'D';
        else return 'F';
    }

    void displayReport() {
        System.out.println("\n--- Student Report ---");
        System.out.println("Name: " + name + " | Roll: " + roll);
        for (int i = 0; i < marks.length; i++)
            System.out.println("Subject " + (i+1) + ": " + marks[i]);
        System.out.printf("Total: %.2f \n", total);
        System.out.printf("Average: %.2f \n", avg);
        System.out.printf("Grade :" , grade);
    }
}

public class ReportGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] sub = new String[n];
         for(int i =0 ; i<n ; i++){
            System.out.println("enter names of subject");
            sub[i] = sc.nextLine();
         }

        double[] marks = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i+1)+ " " + sub[i] + ":");
            marks[i] = sc.nextDouble();

        }

        Student s = new Student(name, roll, marks);
        s.displayReport();
    }
}