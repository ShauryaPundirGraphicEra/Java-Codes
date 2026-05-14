package LAB;
import java.util.*;
class area{
	void area(int l,int b)
	{
		System.out.println("The area of rect is:"+l*b);
	}
	void area(int r)
	{
		System.out.println("The area of circle is:"+(3.14*r*r));
	}
}

public class areamain {

	public static void main(String[] args) {
		int r,l,b;
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the value of r");
		r=sc.nextInt();
		System.out.println("Enter the value of l");
		l=sc.nextInt();
		System.out.println("Enter the value of b");
		b=sc.nextInt();
		area a=new area();
		a.area(l,b);
		a.area(r);
	}

}
