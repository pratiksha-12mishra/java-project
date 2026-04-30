import java.util.*;
import java.io.*;
 // Build a personal expense tracker with the file storage 

 public class expense_tracker{
 static String fileName = "expenses.txt";

    static void addExpense() {
        try {
            Scanner sc = new Scanner(System.in);
            FileWriter fw = new FileWriter(fileName, true);

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            fw.write(amount + "," + category + "\n");
            fw.close();

        } catch (Exception e) {
            System.out.println("Error saving expense.");
        }
    }

    // View expenses
    static void viewExpenses() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Amount: " + data[0] + " , Category: " + data[1]);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("No data found.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    //     System.out.println("expense details");
    //     viewExpenses();
    //    System.out.println("add expense");
    //    addExpense();
    while(true){
        System.out.println("case 1: viewExpenses");
        System.out.println("case 2 : add expense");
        System.out.println("---enter choice---");
    int choice = sc.nextInt();
     switch(choice){
        case 1 : viewExpenses();
                break;
        case 2 :
            addExpense();
            break;
            case 3:
                System.out.println("exit");
                return;

     }}
    
    }
         
}
 