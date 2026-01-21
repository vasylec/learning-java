package lab9;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class SubprojectPanel extends JPanel{
    SubprojectPanel(){
        
        setSize(500,300);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        
        JTextField text = new JTextField(20);
        JTextField text1 = new JTextField(20);
        JButton button = new JButton("Set new SubProject");


        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if(!text.getText().equals(Main.projectName)){
                    JOptionPane.showMessageDialog(button, "Project name does not match the earlier name you've set !!!", "Error", 0);
                }
                else{
                    StringBuilder line = new StringBuilder("");
                    
                    line.append(Main.subProjects);
                    line.append(" "+text1.getText().replace(" ", ""));

                    Main.subProjects = line.toString();


                    JOptionPane.showMessageDialog(button, "All set", "Success", 1);
                }


            }
            
        });



        button.setAlignmentX(CENTER_ALIGNMENT);

        add(new Label("Project name"));
        add(text);
        add(new Label("Project subproject"));
        add(text1);
        add(button);
    }
}
