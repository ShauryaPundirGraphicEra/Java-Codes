package LAB;
import java.awt.*;
import javax.swing.*;

public class MyJPanelDemo extends JFrame
{

	public MyJPanelDemo() 
	{
		JPanel obj; 
		 setTitle("JPanel Demo"); 
	        setVisible(true); 
	        setSize(300,200);
	        //Create a JPanel
	        obj = new JPanel(); 
	        //set the color of a JPanel
	        obj.setBackground(Color.green);
	        //Adding a jpanel to the JFrame
	        add(obj); 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 MyJPanelDemo jP = new MyJPanelDemo(); 
	}

}
