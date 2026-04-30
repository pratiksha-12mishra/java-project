import java.util.*;

// Analye password strength using validation rules

public class pass_strength {
    public static void checkPassword(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        int length = password.length();
        for (int i = 0; i < length; i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        int score = 0;
        if (length >= 8) {score++ ;}
        else {System.err.println("increase length to 8 characters");}
        if (hasUpper) {score++;}
        else{System.out.println("add an upprcase character");}
        if (hasLower) {score++;}
        else{
            System.out.println("add a lower case character");
        }
        if (hasDigit) {score++;}
        else{
            System.out.println("add digit");
        }
        if (hasSpecial) { score++;}
        else{ System.out.println("add a special character");}
        
        System.out.println("\n---password strength---");
        if (score == 5) {
            System.out.println("Strong Password");
        } 
        else {
            System.out.println("Weak Password");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for(int i =0 ; i< 3 ; i++){
        System.out.println("Password Strength Checker");
        System.out.print("Enter password: ");

        String password = scanner.nextLine();

        checkPassword(password);
       scanner.nextLine();
}
    }
}
    

