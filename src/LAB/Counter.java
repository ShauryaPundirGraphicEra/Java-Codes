package LAB;

public class Counter
{
	static int n=0;

	public Counter() 
	{
		n+=1;
	}
	void disp()
	{
		System.out.println("The number of times the instance created is :"+n);
	}

}
class Countmain
{
	public static void main(String args[])
	{
		Counter c1=new Counter();
		Counter c2=new Counter();
		Counter c3=new Counter();
		c3.disp();
		
	}
}
