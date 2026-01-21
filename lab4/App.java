package lab4;

import javax.swing.*;


import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class App extends JFrame{
    JLabel label;
    JButton btn1, btn2;



    App(){
        setTitle("Pagina");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new GridLayout(4, 2));
        setResizable(false);

        label = new JLabel("Are you stupid ?");
        btn1 = new JButton("Yes");
        btn2 = new JButton("No");

        btn2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {


                
                Random rand = new Random();
                Random rand2 = new Random();

                btn2.setBounds(rand.nextInt(491) + 10, rand2.nextInt(491) + 10, btn2.getWidth(), btn2.getHeight());


            }
        });

        btn1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
               
                App2 app2 = new App2();
                app2.setVisible(true);
            }
            
        });

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                App3 app2 = new App3();
                app2.setVisible(true);
            }
        });


        setLayout(new FlowLayout());
        
        add(label);
        add(btn1);
        add(btn2);
    }





    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeLater(new Runnable(){

            @Override
            public void run() {
                App app = new App();
                app.setVisible(true);
            }

        });
    }
}
