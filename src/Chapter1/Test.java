package Chapter1;

public class Test {
	int x,y;
	public Test(int x,int y) 
	{
		this.x=x;
		this.y=y;
	}
	boolean equalTo(Test obj)
	{
		if(obj.x==x && obj.y==y)
		{
			return true;
		}
		else
			return false;
	}
}
class Testobj
{
	public static void main(String[] args)
	{
		Test t1=new Test(10,20);
		Test t2=new Test(10,20);
		Test t3=new Test(-10,-20);
		System.out.println("t1==t2:"+t1.equalTo(t2));
		System.out.println("t1==t3:"+t1.equalTo(t3));
	}
}

