package Chapter1;
import java.util.*;
public class squareroot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number :");
		int x=sc.nextInt();
		for(int i=1;i<x/2;i++)
		{
			if((i*i)==x)
			{
				System.out.println("Square root of number "+x+" is:"+i);
				
			}
		}

	}

}
