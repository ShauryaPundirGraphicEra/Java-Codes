package Chapter1;
import java.util.*;
public class p2
{
  public static void main(String args[])
  {  
    Scanner sc=new Scanner(System.in);
    int num,i,count=0;
    System.out.println("Enter the number   :");
    num=sc.nextInt();
    for(i=2;i<=num;i++)
	{
		for(int j=2;j<=i;j++)
		{
			if(i%j==0)
			{
				count++;
			}
		}	
		if(count==1)
		{
			System.out.println(i);
		
		}
		count=0;
	}
  }
}
