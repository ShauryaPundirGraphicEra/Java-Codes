
import java.awt.event.*;   
import javax.swing.*;

public class MMain implements ActionListener {
    JFrame frame = new JFrame("Shaurya");
    JButton button = new JButton("Integer divide");
    JTextField f1 = new JTextField();
    JTextField f2 = new JTextField();
    JTextField f3 = new JTextField();

    public MMain() {
        frame.setSize(400, 400);
        f1.setBounds(50, 40, 150, 20);
        f2.setBounds(50, 70, 150, 20);
        button.setBounds(50, 130, 95, 30);
        f3.setBounds(50, 160, 300, 30);
        button.addActionListener(this);
        frame.add(button);
        frame.add(f1);
        frame.add(f2);
        frame.add(f3);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s1 = f1.getText();
        String s2 = f2.getText();
        try {
            int x = Integer.parseInt(s1);
            int y = Integer.parseInt(s2);
            int s3 = x / y;
            String s = "" + s3;
            f3.setText(s);
        } catch (Exception ex) {
            f3.setText(ex.toString());
        }
    }

    public static void main(String[] args) {
        MMain m=new MMain();
    }
}
