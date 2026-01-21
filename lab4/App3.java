package lab4;

import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class App3 extends JFrame{
    public App3(){
        setTitle("Pagina");
        setSize(200, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setResizable(false);
        JLabel label2 = new JLabel("Answer first!");
        add(label2);
    }
}
