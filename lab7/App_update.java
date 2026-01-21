// 11.Creează o fereastră care conține o listă (Choice) cu simbolurile aritmetice (+,
// -, /, *), un buton pentru calcul (=), și 3 cutii de editare. Primele două cutii
// sunt pentru introducerea numerelor, iar ultima pentru afișarea rezultatului.
// Extinde aplicația pentru a permite schimbarea opțiunii din listă după ce s-a
// efectuat un calcul și aplicarea imediată a noii operații asupra rezultatelor
// deja calculate.

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App_update extends JFrame{
    JTextField 
    input1 = new JTextField(10),
    input2 = new JTextField(10),
    output = new JTextField(5);

    JButton 
    plus = new JButton("+"),
    minus = new JButton("-"),
    imp = new JButton("/"),
    inm = new JButton("*"),
    egal = new JButton("=");

    JLabel
    label = new JLabel();

    int operation = 5;
    Double num1 = null;
    Double sum = null;
    



    
    
    public App_update(){
        setSize(500,400);
        setLayout(new GridLayout(2, 1));
        setTitle("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        Panel displayPanel = new Panel(new GridLayout(1, 2));
        displayPanel.add(input1);
        displayPanel.add(output);

        output.setEditable(false);
        label.setFont(new Font(label.getFont().getName(), label.getFont().getStyle(), 24));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);


        Panel buttonPanel = new Panel(new GridLayout(1, 2));
        Panel calcButtons = new Panel(new GridLayout(2, 2));
        calcButtons.add(plus);
        calcButtons.add(minus);
        calcButtons.add(imp);
        calcButtons.add(inm);

        buttonPanel.add(calcButtons);
        buttonPanel.add(egal);

        plus.setFont(new Font(plus.getFont().getName(), plus.getFont().getStyle(), 24));
        minus.setFont(new Font(minus.getFont().getName(), minus.getFont().getStyle(), 24));
        inm.setFont(new Font(inm.getFont().getName(), inm.getFont().getStyle(), 24));
        imp.setFont(new Font(imp.getFont().getName(), imp.getFont().getStyle(), 24));
        egal.setFont(new Font(egal.getFont().getName(), egal.getFont().getStyle(), 24));


        plus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(input1.getText().equals("")){

                }
                else{
                    num1 = Double.parseDouble(input1.getText());
                }
                
                
                input1.setText("");
                
                operation = 0;
            }
        });
        minus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(!input1.getText().equals(""))
                    num1 = Double.parseDouble(input1.getText());
                
                
                
                input1.setText("");
                
                operation = 1;
            }
        });
        inm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                num1 = Double.parseDouble(input1.getText());
                
                
                input1.setText("");
                
                operation = 2;
            }
        });
        imp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                num1 = Double.parseDouble(input1.getText());
                
                
                input1.setText("");
                
                operation = 3;
            }
        });



        egal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(input1.getText().isEmpty()){
                    output.setText("Null");
                }
                else{
                    
                    try {
                        switch (operation) {
                            case 0:
                                if(sum != null)
                                    output.setText(String.format("%.2f", sum + Double.parseDouble(input1.getText())));
                                else
                                    output.setText(String.format("%.2f", num1 + Double.parseDouble(input1.getText())));

                                
                                sum = num1 + Double.parseDouble(input1.getText());
                                input1.setText("");
                                break;
                            case 1:
                                
                            
                                output.setText(String.format("%.2f",sum - Double.parseDouble(input1.getText())));
                                sum = num1 - Double.parseDouble(input1.getText());
                                input1.setText("");
                                break;
                            case 2:
                                output.setText(String.format("%.2f",sum * Double.parseDouble(input1.getText())));
                                sum = num1 * Double.parseDouble(input1.getText());
                                input1.setText("");
                                break;
                            case 3:
                                output.setText(String.format("%.2f",sum / Double.parseDouble(input1.getText())));
                                sum = num1 / Double.parseDouble(input1.getText());
                                input1.setText("");
                                
                                break;
                            default:
                                output.setText("nulll");
                                break;
                        }
                    } catch (Exception err) {
                        output.setText("null: " + err.getMessage());
                        
                    }
                    }
                }
            
            
            
            
            
            
        });






        add(displayPanel);
        add(buttonPanel);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            @Override
            public void run() {
                App_update app = new App_update();
                app.setVisible(true);
            }
        });
    }
}