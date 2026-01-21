package lab4;

import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class App2 extends JFrame{
    public App2(){
        setTitle("Pagina");
        setSize(200, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setResizable(false);
        JLabel label2 = new JLabel("I knew it.");
        add(label2);
    }
}
