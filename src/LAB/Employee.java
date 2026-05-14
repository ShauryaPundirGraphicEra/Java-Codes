package LAB;
/*  Design a class named Employee with private fields for name, ID, and salary. Provide public setter and getter methods to modify and view the fields' values, ensuring that the salary cannot be set to a negative value.
   NOT COMPLETED
*/
import java.util.*;
public class Employee
{
    private int ID,Salary;
    private String Name; 
	public Employee(int id,String N,int salary)
	{
		ID=id;
		Name=N;
		Salary=salary;
	}
	
	void disp()
	{
		System.out.println(" "+ID+" "+Name+" "+Salary );
	}

}
class MAINEmployee
{
	public static void main(String[] args)
	{
		Employee e1=new Employee(1234,"Shaurya Pundir",80000);
		e1.disp();
	}
}
