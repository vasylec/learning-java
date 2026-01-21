import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Adăugare Text");
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        JTextField textField = new JTextField(30);
        
        JButton addButton = new JButton("Adaugă Text");
        
        JLabel label = new JLabel("");
        
        frame.add(textField);
        frame.add(Box.createVerticalStrut(10));
        frame.add(addButton);
        frame.add(Box.createVerticalStrut(10)); 
        frame.add(label);
        
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String inputText = textField.getText();
                label.setText(inputText);  
            }
        });

        frame.setVisible(true);
    }
}
