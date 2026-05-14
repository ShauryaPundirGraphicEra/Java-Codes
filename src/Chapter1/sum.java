package Chapter1;
import java.util.*;
public class sum {
   public static void main(String args[])
   { 
	   int x,s=0,d;            //Sum of digit of x
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter a number:");
	   x=sc.nextInt();
	   while(x!=0)
	   {
		   d=x%10;
		   s=s+d;
		   x=x/10;
	   }
	   System.out.println("The sum of digit of number is: "+s);
   }
}
