package Termwork;
import java.util.Scanner;
public class p2main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of the nums variable");
        int n = sc.nextInt();
        
        // Convert the integer to a string
        String s = Integer.toString(n);
        
        // Replace all '0' characters with '1' and store the result
        s = s.replace('0', '1');
        
        // Convert the modified string back to an integer
        int m = Integer.parseInt(s);
        
        // Print the result
        System.out.println("The new number is: " + m);
    }
}
