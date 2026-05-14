package Termwork;
public class p1main {

	public static void main(String[] args) {
		int n=args.length;
		if(n<4)
		{
			System.out.println("The details are not sufficient");
		}
		else
		{
			System.out.println("Name:"+args[0]);
			System.out.println("University Roll No :"+args[1]);
			System.out.println("Course:"+args[2]);
			System.out.println("Semester : "+args[3]);
		}

	}

}
