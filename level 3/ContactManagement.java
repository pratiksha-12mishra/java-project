import java.util.*;
public class ContactManagement{
// Contact class
static class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}


    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addContact() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter phone: ");
        String phone = sc.next();

        contacts.add(new Contact(name, phone));
        System.out.print("Contact added.");
    }

    static void viewContacts() {
        System.out.println("--- Contact List ---");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }

        for (int i = 0; i < contacts.size(); i++) {
            Contact c = contacts.get(i);
            System.out.println((i + 1 )  + " " + c.name + " - " + c.phone);
        }
    }

    static void searchContact() {
        System.out.print("Enter name to search: ");
        String name = sc.next();

        boolean found = false;
        for (Contact c : contacts) {
            if (c.name.equals(name)) {
                System.out.println("Found: " + c.name + " - " + c.phone);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Contact not found.");
        }
    }

    static void deleteContact() {
    System.out.print("Enter name to delete: ");
    String name = sc.next();

    boolean found = false;

    for (int i = 0; i < contacts.size(); i++) {
        if (contacts.get(i).name.equals(name)) {
            contacts.remove(i);
            System.out.println("Contact deleted.");
            found = true;
            break; 
        }
    }

    if (!found) {
        System.out.println("Contact not found.");
    }
}
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
             switch (choice) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: searchContact(); break;
                case 4: deleteContact(); break;
                case 5:
                    System.out.println("exit");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
