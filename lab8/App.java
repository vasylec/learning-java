// (1.4) Build and run "CelsiusConverter" sample application
// 1. Use the package lab_swingbasics.samples from your project.
// 2. Select New / Swing UI Designer / GUI Form, write into textbox form name CelsiusConverter.
// 3. Create the CelsiusConverter app that matches the image below (follow the example here).


package lab8;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class App extends JFrame{
    JLabel c = new JLabel("Celsius"),
           f = new JLabel("Fahrenheit");

    JTextField input = new JTextField();

    JButton convert = new JButton("Convert");
    
    public App(){
        setSize(300,200);
        setTitle("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    
        setLayout(new GridLayout(2, 2));


        convert.addActionListener(_ -> {
            try {
                double celsius = Double.parseDouble(input.getText());
                double fahrenheit = celsius * 9/5 + 32;
                f.setText(String.format("Fahrenheit: %.2f", fahrenheit));
            } catch (NumberFormatException ex) {
                f.setText("Invalid input");
            }
        });

        c.setHorizontalAlignment(SwingConstants.CENTER);
        f.setHorizontalAlignment(SwingConstants.CENTER);
        c.setVerticalAlignment(SwingConstants.CENTER);
        f.setVerticalAlignment(SwingConstants.CENTER);

        add(input);
        add(c);
        add(convert);
        add(f);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new App();
            }
        });
    }
}