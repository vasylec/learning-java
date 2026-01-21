package lab6;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Add_Frame extends JDialog{
    JTextField denumire,cantitate,pret;
    JLabel label_denumire = new JLabel("Denumire:"),
    label_cantitate = new JLabel("Cantitate"),
    label_pret = new JLabel("Pret"),
    label_error = new JLabel("Completati toate campurile!");

    JButton button = new JButton("Adaugare");

    
    
    Add_Frame(JFrame parent){
        super(parent, "Adăugare produs", true); // true = modal
        setTitle("Adaugare produs");
        setResizable(false);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(250,250);


        denumire = new JTextField(25);
        cantitate = new JTextField(25);
        pret = new JTextField(25);

        label_error.setVisible(false);
        label_error.setForeground(Color.RED);


        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if(denumire.getText().isEmpty() || cantitate.getText().isEmpty() || pret.getText().isEmpty()){
                    label_error.setVisible(true);
                }
                else{
                    label_error.setVisible(false);

                    

                    try {
                        App.den = denumire.getText();
                        App.can = cantitate.getText();
                        App.p = pret.getText();

                        // System.out.println(App.den);
                        // System.out.println(App.can);
                        // System.out.println(App.p);

                        JOptionPane.showMessageDialog(rootPane, "Datele au fost salvate cu succes", "Succes", 1);
                        denumire.setText("");
                        cantitate.setText("");
                        pret.setText("");
                    
                    } catch (Exception err) {
                        JOptionPane.showMessageDialog(rootPane, "Eroare: "+err.getMessage(), "Error", 0);
                    }
                }
            }
        });


        add(label_denumire);
        add(denumire);
        add(label_cantitate);
        add(cantitate);
        add(label_pret);
        add(pret);

        add(button);
        add(label_error);
    }   
    
    // public static void main(String[] args) {
    //     SwingUtilities.invokeLater(new Runnable() {

    //         @Override
    //         public void run() {
    //             Add add = new Add();
    //             add.setVisible(true);

    //         }
            
    //     });
    // }
}
