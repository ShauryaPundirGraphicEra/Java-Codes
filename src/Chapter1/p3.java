package Chapter1;

import java.util.Scanner;

public class p3 {

	public static void main(String[] args) {
		int x,s=0,d;            //rev of digit of x
		   Scanner sc=new Scanner(System.in);
		   System.out.println("Enter a number:");
		   x=sc.nextInt();
		   while(x!=0)
		   {
			   d=x%10;
			   s=s*10+d;
			   x=x/10;
		   }
		   System.out.println("The  reverse of number is: "+s);

	}

}
