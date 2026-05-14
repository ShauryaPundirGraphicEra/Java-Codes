package LAB;
import java.util.*;
class p
{
	boolean pwork(String str)
	{
		String rev="";
		for(int i=str.length()-1;i>=0;i++)
		{
			char ch=str.charAt(i);
			rev+=ch;
		}
		return str.equals(rev);
	}
}
public class pallindrome {

	public static void main(String[] args) 
	{
		p p1=new p();
		System.out.println("Enter the string :");
		Scanner sc=new Scanner(System.in);
		String x=sc.nextLine();
		if(p1.pwork(x)==true)
		{
			System.out.println("The strings are pallindrome");
		}
		else
		{
			System.out.println("The strings is not pallindrome");
		}
	}

}
