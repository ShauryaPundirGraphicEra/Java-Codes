package LAB;

import javax.swing.JFrame;

public class MyFrame extends JFrame
{
	public MyFrame() 
	{
		setTitle("Shaurya App");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(480,480);
		setLocation(100,100);
		setVisible(true);
	}

	public static void main(String[] args) 
	{
		MyFrame d=new MyFrame();

	}

}
