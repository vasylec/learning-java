// 4.	Condiție: Creează o interfață cu un JList care conține o listă de 5 orașe și un buton
// "Afișează selecția". Când utilizatorul selectează un oraș din listă și apasă butonul,
// orașul selectat să fie afișat într-un JLabel sub listă.

package lab4;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.*;

public class Application extends JFrame {
    public static JList<String> list;
    public static JLabel label, label2;
    
    
    public Application(){
        setTitle("Program simplu JList");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new GridLayout(3,1));


        String orase[] = {"Chisinau","Balti","Calarasi","Ialoveni","Cahul"};


        list = new JList<>(orase);
        label = new JLabel("Selecteaza un oras.");
        label2 = new JLabel();

        list.addListSelectionListener(new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
                label2.setText("Ati selectat orasul: "+list.getSelectedValue().toString());
            }
            
        });
        
        label2.setHorizontalAlignment(SwingConstants.CENTER);        
        label.setHorizontalAlignment(SwingConstants.CENTER);
        
        label.setFont(new Font("Arial",Font.PLAIN,20));
        label2.setFont(new Font("Arial",Font.PLAIN,20));


        label2.setSize(20,20);
        list.setFont(new Font("Arial",Font.PLAIN,16));

        list.setCellRenderer(new DefaultListCellRenderer() {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            return label;
        }
        });

        add(label);
        add(list);
        add(label2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            @Override
            public void run() {
                Application app = new Application();
                app.setVisible(true);
            }

        });
    }
}
