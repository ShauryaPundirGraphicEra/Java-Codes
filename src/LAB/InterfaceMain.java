package LAB;


import java.util.*;
interface Demo
{
	void volume();
}

class Cone implements Demo
{
	double r,h,v;
	Cone(double r,double h)
	{
		this.r=r;
		this.h=h;
	}
	
	public void volume()
	{
		v=(float) (0.5*3.14*(r*r*h));
		System.out.println("Volume of Cone:"+v);
	}
}

class Hemisphere implements Demo
{
	double r,v;
	Hemisphere(double r)
	{
		this.r=r;
	}
	public void volume()
	{
		v=(double) (0.6666*3.14*(r*r*r));
		System.out.println("Volume of Hemisphere:"+v);
	}
} 

class Cylinder implements Demo
{
	double r,h,v;
	Cylinder(double r,double h)
	{
		this.r=r;
		this.h=h;
	}
	public void volume()
	{
		v=(double) (3.14*(r*r*h));
		System.out.println("Volume of Hemisphere:"+v);
	}
}


public class InterfaceMain {

	public static void main(String[] args) {
		Cone c=new Cone(3.0,1.0);
		c.volume();
		Hemisphere h=new Hemisphere(4.0);
        h.volume();
        Cylinder cl=new Cylinder(4.0,1.0);
        cl.volume();
	}

}
