import javax.swing.*;
import java.awt.*;
 
public class JButtonExample1 {
 
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("JButton Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new FlowLayout());
 
        // JButton with no text or icon
        JButton button1 = new JButton();
        button1.setText("Submit");
        button1.setToolTipText("This is Submit Button");
        frame.add(button1);
 
        // JButton with text
        JButton button2 = new JButton("Reset");
        button2.setToolTipText("This is a Reset Button");
        frame.add(button2);
 
        // Configure JButton using various methods
        button1.setVerticalTextPosition(SwingConstants.BOTTOM);
        button1.setHorizontalTextPosition(SwingConstants.CENTER);
        button2.setVerticalTextPosition(SwingConstants.BOTTOM);
        button2.setHorizontalTextPosition(SwingConstants.CENTER);
//        button1.setMargin(new Insets(10, 10, 10, 10));
//        button1.setEnabled(true);
//        button1.setContentAreaFilled(true);
//        button1.setBorderPainted(true);
     
        // Make the frame visible
        frame.setVisible(true);
    }
}