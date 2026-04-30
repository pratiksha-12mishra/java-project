package level_4;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class file_organizer {

     public static void main(String[] args) {
        System.out.println("start");
        String folderPath =  "C:\\Users\\DELL\\OneDrive\\Desktop\\trial";// Change this to your folder

        File folder = new File(folderPath);
        File[] files = folder.listFiles();

        if (files != null) {
            for (File f: files) {
                if (f.isFile()) {
                    // Simplified: get file extension or use "Others"
                    String name = f.getName();
                    String ext = "Others"; // default

                    int dotidx = name.lastIndexOf(".");
                    if (dotidx != -1) { // file has an extension
                        ext = name.substring(dotidx + 1).toLowerCase();
                    }

                    // Create folder for this type
                    File typeFolder = new File(folderPath + "\\" + ext);
                    typeFolder.mkdir(); // mkdir does nothing if folder exists

                    // Move file
                    try {
                        Files.move(f.toPath(), Path.of(typeFolder.getAbsolutePath(), f.getName()));
                        System.out.println("Moved " + f.getName() + " to " + ext);
                    } catch (IOException e) {
                        System.out.println("Failed to move " + f.getName());
                    }
                }
            }
        }

    }
}
