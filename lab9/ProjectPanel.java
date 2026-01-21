package lab9;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class ProjectPanel extends JPanel{
    ProjectPanel(){
        
        setSize(500,300);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        
        JTextField text = new JTextField(20);
        JTextArea textArea = new JTextArea(10,30);
        JButton button = new JButton("Set new project");


        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if(text.getText().isEmpty() || textArea.getText().isEmpty()){
                    JOptionPane.showMessageDialog(button, "You must fill all blanks area !!!", "Error", 0);
                }
                else{
                    Main.projectName = text.getText();
                    Main.projectDesc = textArea.getText();

                    
                    
                    
                    JOptionPane.showMessageDialog(button, "All set", "Success", 1);
                }


            }
            
        });


        button.setAlignmentX(CENTER_ALIGNMENT);

        add(new Label("Project name"));
        add(text);
        add(new Label("Project description"));
        add(textArea);
        add(button);
    }
}
