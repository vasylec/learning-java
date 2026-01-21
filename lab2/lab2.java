package lab2;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.util.Scanner;


public class lab2 {
    static JFrame frame;
    static JPanel panel;
    static JMenuBar mBar;
    static JMenu m1, m2;
    static JMenuItem mi1, mi2, mi3, mi4;
    static JTextArea textArea, code;
    static String name, description, budget, c;



    private static void initComponents() {
        frame = new JFrame("My Simple Swing App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        panel = new JPanel( new FlowLayout(FlowLayout.LEFT) );
        frame.add(panel);



        mBar = new JMenuBar();
        mBar.setSize(400, 50);
        m1 = new JMenu("Project."); 
        m2 = new JMenu("Testeaza proiectul."); 

        mi1 = new JMenuItem("Create new project");
        mi2 = new JMenuItem("Open a project");
        mi3 = new JMenuItem("Test project.");
        mi4 = new JMenuItem("Delivery project.");

        m1.add(mi1);
        m1.add(mi2);

        textArea = new JTextArea(12, 85);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        panel.add(scrollPane);

        code = new JTextArea(12, 85);
        code.setLineWrap(true);
        code.setWrapStyleWord(true);
        code.setEditable(true);
        JScrollPane scrollPane2 = new JScrollPane(code);
        scrollPane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JLabel codeLabel = new JLabel("Write your code here:");


        JButton save = new JButton("Save code");
        save.setSize(20, 10);

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(textArea.getText().isEmpty()){
                    JOptionPane.showMessageDialog(save,"You need to open a project!","Error", 2);
                }
                else if(code.getText().isEmpty()){
                    JOptionPane.showMessageDialog(save,"There is no code to save!","Error", 2);
                }
                else{
                    try(BufferedWriter writer = new BufferedWriter(new FileWriter("java\\lab2\\"+name+"_code.txt"))){
                        writer.write(code.getText());
                    }
                    catch(Exception err){
                        JOptionPane.showMessageDialog(save,"An error occurred while saving the code.","Error", 0);
                    }




                    JOptionPane.showMessageDialog(save,"Code was successfuly saved!","Success", 1);
                    code.setText("");
                    textArea.setText("");
                    name = "";
                    description = "";
                    budget = "";
                }
            }
        });


        m2.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                
                    System.out.println("TEST");

                throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
            }
            
        });

       
        
        mi1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame newFrame = new JFrame("New Project");
                newFrame.setSize(400, 400);
                newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                newFrame.setVisible(true);
                newFrame.setResizable(false);

                JPanel newPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
                newFrame.add(newPanel);

                JLabel label1 = new JLabel("Project name:");
                JTextField textField1 = new JTextField(20);  
                textField1.setSize(20, 10);

                JLabel label2 = new JLabel("Project description:");
                JTextArea textField2 = new JTextArea(10, 40);    
                textField2.setLineWrap(true);
                JScrollPane scrollPane = new JScrollPane(textField2);
                scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

                JLabel label3 = new JLabel("Budget:");
                JTextField textField3 = new JTextField(20);
                textField3.setSize(40, 10);

                
                JButton button1 = new JButton("Create project");
                button1.setSize(20, 10);
                button1.setHorizontalAlignment(SwingConstants.CENTER);
                
                button1.addActionListener(new ActionListener() {
                    
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        boolean err = false;

                        // JOptionPane.showMessageDialog(newFrame, "Project created successfully!");
                        name = textField1.getText();
                        description = textField2.getText();
                        budget = textField3.getText();
                        
                        
                        
                        System.out.println("Project name: " + name);
                        System.out.println("Project description: " + description);
                        System.out.println("Budget: " + budget);

                        String currentDir = "java\\lab2";
                        String filePath = currentDir + "/" + name + ".txt";

                        File file = new File(currentDir, name + ".txt");
                        if(file.exists()) {
                            System.out.println("File already exists.");
                            JOptionPane.showMessageDialog(newFrame, "Project with this name already exists. Please choose a different name.");
                            err = true;    
                            textField1.setText("");
                            textField2.setText("");
                            textField3.setText("");
                        
                        } else {
                            try(BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath, true))) {
                                writer.write(budget + "\n");
                                writer.write(description + "\n");
                                err = false;
                            } catch (Exception ex) {
                                System.out.println("An error occurred while writing to the file.");
                                ex.printStackTrace();
                            }
                        }


                        
                        if (err == false) {
                            JOptionPane.showMessageDialog(newFrame, "Project created successfully!");
                            newFrame.dispose();
                        }
                        
                    

                        

                        
                    }
                    
                });
                JPanel newRow = new JPanel(new GridLayout(1,1));
                newRow.add(button1);

                JPanel row1 = new JPanel();
                row1.setLayout(new BoxLayout(row1, BoxLayout.Y_AXIS));
                
                row1.add(label1);
                row1.add(textField1);
                row1.add(label2);
                row1.add(scrollPane);
                row1.add(label3);
                row1.add(textField3);
                
                
                // newPanel.add(label1);
                // newPanel.add(textField1);
                // newPanel.add(label2);
                // newPanel.add(scrollPane);
                // newPanel.add(label3);
                // newPanel.add(textField3);
                newPanel.add(row1);
                newPanel.add(newRow);
            }
            
        });

        mi2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                FileDialog fileDialog = new FileDialog(frame, "Open Project", FileDialog.LOAD);
                fileDialog.setDirectory("java\\lab2");
                fileDialog.setFile("*.txt");
                fileDialog.setVisible(true);
                String filePath = fileDialog.getDirectory() + fileDialog.getFile();

                if (fileDialog.getFile() == null) {

                    JOptionPane.showMessageDialog(frame, "No file selected.");

                    System.out.println("No file selected.");
                    return;
                }else{
                    textArea.setText("");
                    try {
                        name = fileDialog.getFile().replace(".txt", "");
                        textArea.append("Project name: " + fileDialog.getFile().replace(".txt", "") + "\n");
                        textArea.append("====================================\n");
                        textArea.append("Budget: ");                        
                        
                        Scanner in = new Scanner(new File(filePath));


                        if(in.hasNextLine()) {
                            String line = in.nextLine();
                            budget = line;
                            textArea.append(line + "$\n");
                            textArea.append("\n");
                            textArea.append("Description: \n");
                        }



                        description = ""; 
                        while(in.hasNextLine()) {
                            String line = in.nextLine();
                            description = description + line + "\n";
                            textArea.append(line + "\n");
                        }


                        in.close();
                    
                        try {
                            Scanner input = new Scanner(new File("java\\lab2\\"+name+"_code.txt"));
                            c = "";
                            while(input.hasNextLine()) {
                                String line = input.nextLine();
                                c = c + line + "\n";
                            }
                            input.close();
                            code.setText(c);
                        } catch (Exception err) {
                            code.setText("No code for this project.");
                        }
                    }
                    catch (Exception ex) {
                        System.out.println("An error occurred while opening the file.");
                        ex.printStackTrace();
                    }
                }








                System.out.println("Project opened successfully!");
            }
        });

        mi3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                if(textArea.getText().isEmpty()){
                    JOptionPane.showMessageDialog(frame, "You need to open a project at first.");
                    return;
                }
                else{
                    File file = new File("java\\lab2\\test_reports\\"+name+"_report.txt");

                    if(file.exists()) {
                        JOptionPane.showMessageDialog(frame, "Test report for this project already exists.");
                        return;    
                    }
                    else{
                        try(BufferedWriter writer = new BufferedWriter(new java.io.FileWriter("java\\lab2\\test_reports\\"+name+"_report.txt"))) {
                            writer.write("Project name: " + name + "\n");
                            writer.write("====================================\n");
                            writer.write("Budget: " + budget + "$\n");
                            writer.write("\n");
                            writer.write("Description: \n" + description + "\n");
                            writer.write("Code:\n");

                            
                            try {
                                Scanner in = new Scanner(new FileReader(new File("java\\lab2\\"+name+"_code.txt")));

                                System.out.println("java\\lab2\\"+name+"_code.txt");

                                while(in.hasNextLine()){
                                    writer.write(in.nextLine() + "\n");
                                }

                                in.close();
                            } catch (Exception err) {
                                writer.write("null");
                            }


                            


                        } catch (Exception ex) {
                            System.out.println("An error occurred while writing the test report.");
                            ex.printStackTrace();
                        }

                    }
                    

                    JOptionPane.showMessageDialog(frame, "Project was send for testing!");
                    code.setText("");
                    textArea.setText("");
                    return;
                }
            }
        });

        mi4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){


                if(textArea.getText().isEmpty()){
                    JOptionPane.showMessageDialog(frame, "You need to open a project at first.");
                    return;
                }
                else if(new File("java\\lab2\\delivery\\"+name+".txt").exists()){
                    JOptionPane.showMessageDialog(save, "The Project has already been sent !", "Alert", 2);
                    return;
                }
                else{

                    File file = new File("java\\lab2\\test_reports\\"+name+"_report.txt");
                    File file_pass = new File("java\\lab2\\test_reports\\"+name+"_report_pass.txt");
                    File file_decline = new File("java\\lab2\\test_reports\\"+name+"_report_decline.txt");
                    
                    if(!file.exists() && !file_pass.exists() && !file_decline.exists()){
                        JOptionPane.showMessageDialog(save, "There is no report for this project!", "Error", 0);
                        return;
                    }
                    else if(file.exists()){
                        JOptionPane.showMessageDialog(save, "Project was not tested yet!", "Error", 2);
                    }
                    else if(file_decline.exists()){
                        JOptionPane.showMessageDialog(save, "Project didn't pass the test.", "Error", 0);
                    }
                    else if(file_pass.exists()){
                        JOptionPane.showMessageDialog(save, "Project was successfully tested. Sending the project!", "Success", 1);
                    
                        try(BufferedWriter writer = new BufferedWriter(new FileWriter(new File("java\\lab2\\delivery\\"+name+".txt")))){
                            writer.write("Project name: "+name+"\n");
                            writer.write("===================================="+"\n");
                            writer.write("Budget: "+budget+"$\n\n");
                            writer.write("Description: "+description+"\n\n");
                            writer.write("Code: "+c);
                        }
                        catch(Exception err){
                            JOptionPane.showMessageDialog(save, "There was an error while sending the project!", "Error!", 0);
                            return;
                        }

                        JOptionPane.showMessageDialog(save, "Project send successfuly", "Success", 1);

                    
                    }




                }




            }
        });



        m1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                System.out.println("TEST");
                throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
            }
        });


        



        mBar.add(m1);
        mBar.add(mi3);
        mBar.add(mi4);


        panel.add(mBar);
        panel.add(scrollPane);
        panel.add(codeLabel);
        panel.add(scrollPane2);
        panel.add(save);






        frame.setVisible(true);
    }



    public static void main(String[] args) {
        initComponents();    
        frame.setVisible(true);
        
        
        
        
       
    }
}