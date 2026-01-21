package lab9;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class OpenProject extends JPanel{

    static String projectName, subProjects, tasks;

    JTextArea textArea = new JTextArea();
    
    OpenProject(){
        setSize(500,300);
        setLayout(new BorderLayout());

        textArea.setSize(300,200);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(500, 300));
    
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(OpenProject.this);

        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                StringBuilder sb = new StringBuilder();
                
                String line;

                projectName = reader.readLine();
                subProjects = reader.readLine();
                


                while ((line = reader.readLine()) != null) {
                    

                    sb.append(line).append("\n");

                    tasks = sb.toString();
                }


                

                textArea.setText(sb.toString());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(OpenProject.this,"Error reading file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }


        Panel allPanel = new Panel();
        allPanel.setLayout(new BoxLayout(allPanel, BoxLayout.Y_AXIS));


        TextField a = new TextField();
        a.setEditable(false);
        a.setText(projectName);
        a.setSize(40,40);

        allPanel.add(a);        
        

        String[] subProjects_array = subProjects.trim().split(" ");

        Panel panel1 = new Panel();
        panel1.setSize(100,100);
        Panel panel2 = new Panel();
        panel2.setSize(100,100);


        

        for (String string : subProjects_array) {
            
            TextField textField = new TextField(10);
            textField.setEditable(false);
            textField.setText(string);
            textField.setSize(100,40);
            


            panel1.add(textField);
        }
            
        String[] tasks_array = tasks.split("\n");

        for (String string : tasks_array) {

            TextArea textArea = new TextArea(40,20);
            textArea.setEditable(false);
            textArea.setText(string);

            ScrollPane scrollPane = new ScrollPane();
            scrollPane.setSize(150,250);
            
            scrollPane.add(textArea);
            

            // TextField textField = new TextField(10);
            // textField.setEditable(false);
            // textField.setText(string);
            // textField.setSize(100,40);


            panel2.add(scrollPane);
        }
        
        allPanel.add(panel1);
        allPanel.add(panel2);


        add(allPanel);

        
        // add(scroll);
        
    }


        
}

