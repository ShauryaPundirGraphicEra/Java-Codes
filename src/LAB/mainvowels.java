package LAB;
import java.util.*;
class vowels
{
    int countvowels(String str) 
    {
        int count = 0;
        for (int i = 0; i < str.length(); i++) { // Corrected loop condition
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count += 1;
            }
        }
        return count;
    }

}
public class mainvowels
{
	public static void main(String args[]) 
	{
		vowels v1=new vowels();
        int co;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String x = sc.nextLine();
        co = v1.countvowels(x);
        System.out.println("No of vowels in " + x + " is: " + co); // Added space after "in"
    }
}