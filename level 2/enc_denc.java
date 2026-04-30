
import java.io.*;
public class enc_denc {
// encrypt and decrypt text files using basic algorithms
  
    public static String encrypt(String text, int key) {
        StringBuilder sb = new StringBuilder();

        for (char ch : text.toCharArray()) {
            sb.append((char) (ch + key));
        }

        return sb.toString();
    }

    // Decrypt text
    public static String decrypt(String text, int key) {
        StringBuilder sb = new StringBuilder();
        

        for (char ch : text.toCharArray()) {
            sb.append((char) (ch - key));
        }

        return sb.toString();
    }

    // Read file
    public static String readFile(String fileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(fileName));
        StringBuilder content = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            content.append(line).append("\n");
        }

        reader.close();
        return content.toString();
    }

    // Write file
    public static void writeFile(String fileName, String content) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        writer.write(content);
        writer.close();
    }

    public static void main(String[] args) {
        String inputFile = "input.txt";
        String encryptedFile = "encrypted.txt";
        String decryptedFile = "decrypted.txt";

        int key = 3; // shift value

        try {
            // Read original file
            String originalText = readFile(inputFile);

            // Encrypt
            String encryptedText = encrypt(originalText, key);
            writeFile(encryptedFile, encryptedText);

            // Decrypt
            String decryptedText = decrypt(encryptedText, key);
            writeFile(decryptedFile, decryptedText);
            System.out.println("Encrypted: " + encryptedFile);
            System.out.println("Decrypted: " + decryptedFile);

        } catch (IOException e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }
}
    

