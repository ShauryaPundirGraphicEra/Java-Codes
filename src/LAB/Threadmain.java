package LAB;

class ThreadCount extends Thread
{
	private int threadno;
	public ThreadCount(int threadno)
	{
		this.threadno=threadno;
	}
	public void run() 
	{
		try {
			countThread();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void countThread() throws InterruptedException
	{
		for(int i=0;i<5;i++)
		{
			Thread.sleep(500);
			System.out.println("Thread No."+threadno+"Iteration"+i);
		}
	}
}


/*write a java file handlinf prog to count and display thr no of pallindrome present in thr text file*/
public class Threadmain {

	public static void main(String[] args) throws InterruptedException
	{
		long startTime=System.currentTimeMillis();
		for(int i=0;i<10;i++)
		{
			ThreadCount t1=new ThreadCount(i);
			t1.start();
		}
		Thread.sleep(3000);
		System.out.println("Main thread is exiting.....");
		long endTime=System.currentTimeMillis();
		System.out.println("Time taken:"+(endTime-startTime)/1000+" seconds");

	}

}
