package lab9;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame{
    JMenuBar menuBar = new JMenuBar();
    JMenu menu1 = new JMenu("Project");
    JMenuItem m1 = new JMenuItem("New project");
    JMenuItem m2 = new JMenuItem("New subproject");
    JMenuItem m3 = new JMenuItem("New task");
    JMenuItem m4 = new JMenuItem("Open project");
    JMenuItem m7 = new JMenuItem("Save project");
    JMenu menu2 = new JMenu("Edit & report");
    JMenuItem m5 = new JMenuItem("Edit project");
    JMenuItem m6 = new JMenuItem("Create new report");

    

    public static String projectName = "";
    public static String projectDesc = "";
    public static String subProjects = "";
    public static String tasks = "";
    
    

    Main(){
        setTitle("Lab 9");
        setSize(600,400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(this.getContentPane(), BoxLayout.Y_AXIS));


        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        menuPanel.add(menuBar);
        menuPanel.setSize(this.getWidth(),20);
        
        
        menu1.add(m1);
        menu1.add(m2);
        menu1.add(m3);
        menu1.add(m4);
        menu1.add(m7);

        menu2.add(m5);
        menu2.add(m6);

        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.setSize(400,20);
        
        Panel worksheetPanel = new Panel();
        worksheetPanel.setVisible(true);
        ProjectPanel p1 = new ProjectPanel();
        SubprojectPanel p2 = new SubprojectPanel();
        TaskPanel p3 = new TaskPanel();
        
        m6.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println(projectName + "\n");
                System.out.println(projectDesc + "\n");
                System.out.println("subprojects"+subProjects + "\n");
                System.out.println(tasks + "\n");



            }
            
        });
        
        m1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                worksheetPanel.removeAll();   
                worksheetPanel.add(p1);
                worksheetPanel.revalidate();  
                worksheetPanel.repaint();     
            }
        });
       
        m2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                worksheetPanel.removeAll();   
                worksheetPanel.add(p2);
                worksheetPanel.revalidate();  
                worksheetPanel.repaint();     
            }
        });
       
        m3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                worksheetPanel.removeAll();   
                worksheetPanel.add(p3);
                worksheetPanel.revalidate();  
                worksheetPanel.repaint();     
            }
        });
        m4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                OpenProject p4 = new OpenProject();
                p4.setSize(400,200);
                worksheetPanel.removeAll();   
                worksheetPanel.add(p4);
                worksheetPanel.revalidate();  
                worksheetPanel.repaint();     
            }
        });
       



        
        // worksheetPanel.add(new SubprojectPanel());



        add(menuPanel);
        add(worksheetPanel);
        

    }




    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){

            @Override
            public void run() {
                new Main().setVisible(true);
            }
            
        });
    }
}