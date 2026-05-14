package Chapter1;
public class Program1
{

	public static void main(String args[]) 
	{
		int i,count=0;
		for(i=2;i<=50;i++)
		{
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					count++;
				}
			}	
			if(count==0)
			{
				System.out.println(i);
			
			}
			count=0;
		}
	}
}
