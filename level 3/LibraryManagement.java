import java.util.*;
// console based library management system 
public class LibraryManagement{
static class Book{
    int id;
    String name;
    boolean isIssued;

    Book(int id, String name) {

        this.id = id;
        this.name = name;
        this.isIssued = false;
    }
}
    static Book[] books = new Book[100];
    static int count = 0;

    public static void addBook(Scanner sc) {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        books[count] = new Book(id, name);
        count++;
        System.out.println("Book added successfully!\n");
    }

    public static void viewBook() {
        if (count == 0) {
            System.out.println("No books available.\n");
            return;
        }
        System.out.println("--- Book List ---");
        for (int i = 0; i < count; i++) {
            System.out.print("ID: " + books[i].id +
                    ", Name: " + books[i].name );
        }
        System.out.println();
    }

    public static void issueBook(Scanner sc) {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                if (!books[i].isIssued) {
                    books[i].isIssued = true;
                    System.out.println("Book issued successfully");
                } else {
                    System.out.println("Book already issued");
                }
                return;
            }
        }

        System.out.println("Book not found.\n");
    }

    public static void returnBook(Scanner sc) {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].id == id) {
                if (books[i].isIssued) {
                    books[i].isIssued = false;
                    System.out.println("Book returned successfully");
                } else {
                    System.out.println("Book was not issued");
                }
                return;
            }
        }

        System.out.println("Book not found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== Library =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    viewBook();
                    break;
                case 3:
                    issueBook(sc);
                    break;
                case 4:
                    returnBook(sc);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.\n");
            }
        }
    }
  

}

