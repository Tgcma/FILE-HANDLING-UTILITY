import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingUtility {
    public static void writeFile(String fileName) {
        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Welcome to CODTECH Internship\n");
            writer.write("This file demonstrates file handling in Java.\n");
            writer.close();
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error while writing file.");
        }
    }

     public static void readFile(String fileName) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            System.out.println("\nReading file content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error while reading file.");
        }
    }

        public static void modifyFile(String fileName) {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write("File modified successfully.\n");
            writer.write("Thank you CODTECH.\n");
            writer.close();
            System.out.println("\nFile modified successfully.");
        } catch (IOException e) {
            System.out.println("Error while modifying file.");
        }
    }

      public static void main(String[] args) {
        String fileName = "codtech_file.txt";

        writeFile(fileName);   
        readFile(fileName);    
        modifyFile(fileName); 
        readFile(fileName);    }
}
