// 4.	Creează o interfață care să includă un JList cu o listă de filme și un JComboBox 
// cu categoriile „Vizionat” și „De vizionat”. La selectarea unui film și alegerea unei 
// categorii din JComboBox, mută filmul respectiv într-o listă asociată categoriei selectate, 
// utilizând două JList-uri (unul pentru fiecare categorie)

package lab5;

import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class App extends JFrame{
    
    public static JList<String> l1, l2; //l1 - nevizionate, l2 - vizionate
    public static JLabel label1 = new JLabel("Filme nevizionate");
    public static JLabel label2 = new JLabel("Filme vizionate");
    public static JButton button = new JButton("Film Vizionat");
    public static JLabel alert = new JLabel("Selectati un film");
    
    String s1[] = {
        "The Shawshank Redemption",
        "The Godfather",
        "The Dark Knight",
        "Inception",
        "Pulp Fiction",
        "Fight Club",
        "Forrest Gump",
        "The Matrix",
        "Interstellar",
        "The Lord of the Rings: The Return of the King"
    };
    String s2[] = {
        "Gladiator",    
        "Titanic",
        "Avatar",
        "The Avengers"
    };

    
    
    App(){
        setTitle("Lista mea de filme");
        setIconImage(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800,600);
        setLayout(new GridLayout(3,2));

        l1 = new JList<>(s1);
        l2 = new JList<>(s2);
 
        label1.setHorizontalAlignment(SwingConstants.CENTER); 
        label2.setHorizontalAlignment(SwingConstants.CENTER); 

        alert.setForeground(Color.RED);
        alert.setVisible(false);

        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if(!l1.isSelectionEmpty()){
                    
                    
                    alert.setVisible(false);

                    if(l1.getSelectedIndex()==-1) return;

                    //adauga item-ul selectat in l2
                    DefaultListModel<String> model2 = new DefaultListModel<>();
                    for(int i=0; i<s2.length; i++){
                        model2.addElement(s2[i]);
                    }
                    model2.addElement(l1.getSelectedValue().toString());
                    s2 = new String[model2.getSize()];
                    for(int i=0; i<model2.getSize(); i++){
                        s2[i] = model2.getElementAt(i);
                    }
                    l2.setModel(model2);
                    


                    //sterge un item din l1 care este selectat
                    DefaultListModel<String> model1 = new DefaultListModel<>();
                    for(int i=0; i<s1.length; i++){
                        model1.addElement(s1[i]);
                    }
                    model1.removeElement(l1.getSelectedValue().toString());
                    l1.setModel(model1);
                    s1 = new String[model1.getSize()];
                    for(int i=0; i<model1.getSize(); i++){
                        s1[i] = model1.getElementAt(i);
                    }
                }
                else{
                    alert.setVisible(true);
                }
            }
        });


        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(button);
        panel.add(alert);

        button.setAlignmentX(CENTER_ALIGNMENT);
        alert.setAlignmentX(CENTER_ALIGNMENT);


        JScrollPane scroll1 = new JScrollPane(l1);
        JScrollPane scroll2 = new JScrollPane(l2);

        add(label1);
        add(label2);
        add(scroll1);
        add(scroll2);
        add(panel);


    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                App app = new App();
                app.setVisible(true);
            }
        });
    }
}
