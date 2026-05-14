package LAB;
import java.util.*;


class Emp
{
	String name;
	int eid,deptid;
	void display(String name,int eid,int deptid)
	{
		this.name=name;
		this.eid=eid;
		this.deptid=deptid;
		try
		{
			if(!(name.charAt(0)>=65 && name.charAt(0)<=90))
	
		{	
			throw new ArithmeticException("The first letter is not Capital");
		}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		try 
		
		{
			if(!(eid>=2001 && eid<=5001))
		   {
			throw new Exception("The employee id id not in range of 2001 - 5001.");
		   }
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		try
		{
		if(!(deptid>=1 && deptid<=5))
		{
			throw new Exception("The dept id is not in the rage of 1 - 5.");
		}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
        System.out.println("Name :"+name +"\nEmp id: "+eid+"\nDept ID: "+deptid);
			
	}
}


public class EmployeeMain {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Employee name ,Employee id and Department ID:");
          String name=sc.next();
          int eid=sc.nextInt();
          int deptid=sc.nextInt(); 
          Emp e=new Emp();
		  e.display(name,eid,deptid);
	}

}
