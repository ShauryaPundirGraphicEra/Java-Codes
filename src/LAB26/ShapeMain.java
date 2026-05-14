package LAB26;

abstract class Shape
{
   int l,b,e;
   float r;
   Shape(int a,int b)
   {
	   l=a;
	   this.b=b;
   }
   Shape(int e)
   {
	   this.e=e;
   }
   Shape(float r)
   {
	   this.r=r;
   }
   abstract void area();
//   abstract void sqaure_area();
//   abstract void circle_area();
}

class Rectangle extends Shape
{
    Rectangle(int a1 ,int b1)
	   {
		   super(a1,b1);
	   }
	void area()
	{
		System.out.println("The area of rectangle is: "+l*b);
	}
}
class Square extends Shape
{
	Square(int a)
	{
		super(a);
	}
	void area()
	{
		System.out.println("The are of square is :"+e*e);
	}
}
class Circle extends Shape
{
	Circle(float a)
	{
		super(a);
	}
	void area()
	{
		System.out.println("The are of square is :"+2*3.14*r);
	}
}


public class ShapeMain {

	public static void main(String[] args)
	{
		Rectangle r=new Rectangle(10,5);
		Square s=new Square(10);
        Circle c=new Circle((float) 7.0);
        r.area();
        s.area();
        c.area();
	}

}
