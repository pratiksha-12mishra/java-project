import java.security.SecureRandom;
import java.util.*;
public class password_generation{
    // generate a secure random password based on user preferences

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789@#*&$";
        SecureRandom random = new SecureRandom();

        String password = "";

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            password = password + chars.charAt(index);
        }

        System.out.println("Generated Password: " + password);

        sc.close();
    }
}

    

