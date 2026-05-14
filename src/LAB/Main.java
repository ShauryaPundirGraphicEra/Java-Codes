package LAB;

interface A
{
	void speak();
}
interface one extends A
{
	void name();
}
interface two extends A
{
	void type();
}
class B implements one,two
{
	public void speak()
	{
		System.out.println("Fuck");
	}
	public void name()
	{
		System.out.println("Hen");
	}
	@Override
	public void type() {
		System.out.println("Animal");
	}
}

public class Main {

	public static void main(String[] args) {
		B ob =new B();
		ob.speak();
		ob.name();
		ob.type();
	}

}

