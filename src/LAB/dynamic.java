package LAB;
class a 
{
	void shaurya()
	{
		System.out.println("shaurya got placement");
	}
}
class b extends a
{
	void shaurya()
	{
		System.out.println("package of 10000");
	}
}
public class dynamic 
{
	public static void main(String[] args) 
	{
		a obj = new b();
		obj.shaurya();
	}

}
