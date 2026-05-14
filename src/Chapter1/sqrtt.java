package Chapter1;
import java.util.*;
public class sqrtt {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int flag=0,pos=0;
		int [] Books= {100,101,102,103,104,105,106,107,108,109,110,111,112,113,114};
		System.out.println("Enter the book id to find: ");
		int x=sc.nextInt();
		for(int i: Books)
		{
			pos+=1;
			if(i==x)
			{
				System.out.println("Book present in "+pos);
				flag=1;
			}
		}
		if(flag==0)
		{
			System.out.println("Book not found");
		}
	}

}
