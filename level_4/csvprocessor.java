package level_4;
// CSV data processor for summaries and analytics
import java.io.*;
import java.util.*;
public class csvprocessor {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\sysslan main\\sysslan tasks\\level_4\\data.csv"; // CSV file name

        List<String[]> data = new ArrayList<>();

        // Reading CSV file
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                data.add(values);
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (data.size() <= 1) {
            System.out.println("no data found!");
            return;
        }

        // Header row
        String[] header = data.get(0);
        int cols = header.length;

        double[] sum = new double[cols];
        double[] min = new double[cols];
        double[] max = new double[cols];

        Arrays.fill(min, Double.MAX_VALUE);
        Arrays.fill(max, Double.MIN_VALUE);

        int rowCount = data.size() - 1;

        // Processing data
        for (int i = 1; i < data.size(); i++) {
            String[] row = data.get(i);

            for (int j = 1; j < cols; j++) { 
            double value = Double.parseDouble(row[j]);
                sum[j] += value;
                if (value < min[j]) min[j] = value;
                if (value > max[j]) max[j] = value;}
    
        }

        // Output results
        System.out.println("CSV Data Analytics:\n");

        for (int j = 1; j < cols; j++) {
            double avg = sum[j] / rowCount;

            System.out.println("Column: " + header[j]);
            System.out.println("Sum = " + sum[j]);
            System.out.println("Average = " + avg);
            System.out.println("Min = " + min[j]);
            System.out.println("Max = " + max[j]);
            System.out.println("----------------------");
        }
    }
}
// package level_4;

// import java.io.*;
// import java.util.*;

// public class csvprocessor {
//     public static void main(String[] args) {
//         String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\sysslan main\\sysslan tasks\\level_4\\data.csv";
        
//         List<String[]> data = new ArrayList<>();
        
//         // Reading CSV file
//         try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//             String line;
//             while ((line = br.readLine()) != null) {
//                 String[] values = line.split("[,\\s]+");
//                 data.add(values);
//             }
//         } catch (Exception e) {
//             System.out.println("Error reading file: " + e.getMessage());
//             return;
//         }
        
//         if (data.size() <= 1) {
//             System.out.println("No data found!");
//             return;
//         }
        
//         // Header row
//         String[] header = data.get(0);
//         int cols = header.length;
        
//         System.out.println("Cols found: " + cols); // debug line
        
//         double[] sum = new double[cols];
//         double[] min = new double[cols];
//         double[] max = new double[cols];
        
//         Arrays.fill(min, Double.MAX_VALUE);
//         Arrays.fill(max, Double.MIN_VALUE);
        
//         int rowCount = data.size() - 1;
        
//         // Processing data
//         for (int i = 1; i < data.size(); i++) {
//             String[] row = data.get(i);
//             for (int j = 1; j < cols; j++) {
//                 try {
//                     double value = Double.parseDouble(row[j].trim());
//                     sum[j] += value;
//                     if (value < min[j]) min[j] = value;
//                     if (value > max[j]) max[j] = value;
//                 } catch (NumberFormatException e) {
//                     System.out.println("Skipping bad value: " + row[j]);
//                 }
//             }
//         }
        
//         // Output results
//         System.out.println("CSV Data Analytics:\n");
        
//         for (int j = 1; j < cols; j++) {
//             double avg = sum[j] / rowCount;
//             System.out.println("Column: " + header[j].trim());
//             System.out.println("Sum = " + sum[j]);
//             System.out.println("Average = " + avg);
//             System.out.println("Min = " + min[j]);
//             System.out.println("Max = " + max[j]);
//             System.out.println("--------------------");}}}