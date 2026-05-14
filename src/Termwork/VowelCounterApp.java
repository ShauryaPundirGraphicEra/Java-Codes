package Termwork;
import java.awt.event.*;
import javax.swing.*;

public class VowelCounterApp implements ActionListener {
    JFrame frame = new JFrame("Shaurya");
    JButton button = new JButton("Count Number of Vowels");
    JTextField f1 = new JTextField();
    JTextField f2 = new JTextField();

    public VowelCounterApp() {
        frame.setSize(400, 400);
        f1.setBounds(50, 40, 150, 20);
        f2.setBounds(50, 70, 150, 20);
        button.setBounds(50, 130, 95, 30);
        button.addActionListener(this);
        frame.add(button);
        frame.add(f1);
        frame.add(f2);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s1 = f1.getText();
        int count = 0;
        try {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) == 'a' || s1.charAt(i) == 'e' || s1.charAt(i) == 'i' || s1.charAt(i) == 'o'
                        || s1.charAt(i) == 'u') {
                    count++;
                }
            }
            String s = "" + count;
            f2.setText(s);
        } catch (Exception ex) {
            f2.setText(ex.toString());
        }
    }

    public static void main(String[] args) {
        new VowelCounterApp();
    }
}
