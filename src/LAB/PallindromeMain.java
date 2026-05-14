package LAB;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class PallindromeMain {

    public static boolean isPalindrome(String word) {
        StringBuilder reversed = new StringBuilder(word).reverse();
        return word.equalsIgnoreCase(reversed.toString());
    }

    public static void main(String[] args) {

        File file = new File("pallin.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("File is Created");
            } else {
                System.out.println("There was a problem while creating the file");
            }
        } catch (IOException e) {
            System.out.println("Exception caught in creating the file ");
            e.printStackTrace();
        }

        try {
            FileWriter writer = new FileWriter(file);
            writer.write("Hello madam how are you");
            writer.close();

        } catch (IOException e) {
            System.out.println("Error found in writing the file");
            e.printStackTrace();
        }

        try {
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line;
            int palindromeCount = 0;
            while ((line = bufferedReader.readLine()) != null) 
            {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    if (isPalindrome(word)) {
                        palindromeCount++;
                    }
                }
            }
            bufferedReader.close();
            System.out.println("Number of palindrome words: " + palindromeCount);

        } catch (IOException e) {
            System.out.println("Error found in reading the file");
            e.printStackTrace();
        }
    }
}


//write a java prog to create a interface  and make classes cone,clinder and hemisphere that implements the interface,using these three classes that 

/*write a java file handlinf prog to count and display thr no of pallindrome present in thr text file*/