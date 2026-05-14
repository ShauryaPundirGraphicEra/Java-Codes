package LAB;
import java.util.*;
import java.io.*;
import java.io.File;

public class Filehandling {
    public static void main(String[] args) {
       File dir =new File("LAB");
       dir.mkdir();
    	File file = new File("LAB\\SS.txt");

        try {
            if (file.createNewFile()) {
                System.out.println("File created at"+ file.getAbsolutePath());
            } else {
                System.out.println("File already exists at"+ file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Error found in creating the file");
        }

        try {
            FileWriter writer = new FileWriter(file);
            writer.write("Hi Bla bla bla bkan");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error found in writing the file");
        }

        try {
            FileReader r = new FileReader(file);
            int ch;
            while ((ch = r.read()) != -1) {
                System.out.print((char) ch);
            }
            r.close(); 
        } catch (IOException e) {
            System.out.println("Error found in reading the file");
        }
    }
}
