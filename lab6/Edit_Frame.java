package lab6;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Edit_Frame extends JDialog{
    JTextField denumire,cantitate,pret;
    JLabel label_denumire = new JLabel("Denumire:"),
    label_cantitate = new JLabel("Cantitate"),
    label_pret = new JLabel("Pret"),
    label_error = new JLabel("Completati toate campurile!");

    JButton button = new JButton("Editare");

    
    
    Edit_Frame(JFrame parent, String den, String cant, String p){
        super(parent, "Editare produs", true); // true = modal
        setTitle("Editare produs");
        setResizable(false);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(250,250);

        //seteaza defaultcloseoperation ca sa execute buttonul de editare




        denumire = new JTextField(25);
        cantitate = new JTextField(25);
        pret = new JTextField(25);

        denumire.setText(den);
        cantitate.setText(cant);
        pret.setText(p);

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

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                button.doClick();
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
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {
                Edit_Frame e = new Edit_Frame(null,"Ryzen","2","1000");
                e.setVisible(true);

            }
            
        });
    }
}
