package lab9;

import java.awt.*;
import javax.swing.*;

public class TaskPanel extends JPanel{
    TaskPanel(){
        
        setSize(500,300);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        
        JTextField text = new JTextField(20);
        JTextField text1 = new JTextField(20);
        JButton button = new JButton("Set new Task");

        button.setAlignmentX(CENTER_ALIGNMENT);

        add(new Label("Project name"));
        add(text);
        add(new Label("Project task"));
        add(text1);
        add(button);
    }
}
