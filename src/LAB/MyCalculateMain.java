package LAB;
import java.util.*;

class MyCalculate
{
   int n,exp;
   int power(int n,int exp) throws Exception 
   {
	   if(n<0 || exp<0)
	   {
		   throw new Exception("The number n & e shoulbe non negative");
	   }
	   else
	   {
		   this.n=n;
		   this.exp=exp;
		   double num=Math.pow(n,exp);
		   return (int)num;
	   }
   }
}

public class MyCalculateMain {

	public static void main(String[] args) throws Exception 
	{
      MyCalculate obj=new MyCalculate();
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter the value of number and the exponent:");
     
      try
      {
       int n=sc.nextInt();
       int exp=sc.nextInt();
       int a=obj.power(n,exp);
       System.out.println(n+"^"+exp+"="+a);
      }
    
      catch(Exception e)
      {
        System.out.println(e);
        e.printStackTrace();
      }
      finally
      {
    	 System.out.println("Program Terminated");
      }

    }
}
