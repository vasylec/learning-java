// 1.	Creează o aplicație care gestionează o listă dinamică de produse. 
// Fiecare produs va avea un nume, preț și cantitate. Utilizatorul poate 
// adăuga, edita sau șterge produse dintr-o listă vizualizată într-un tabel 
// (JTable), și poate sorta lista după preț sau cantitate.

package lab6;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App extends JFrame{
    JTable table;
    DefaultTableModel tableModel;
    String data[][] = {
        {"Ryzen 5 4600G", "8", "2500"},
        {"Ryzen 5 5600G", "6", "2400"},
        {"Intel core i9 123H", "6", "3000"},
        {"Intel Core i7 200H", "6", "8400"},
        {"Intel Core i5 800H", "6", "5400"},
    };
    String col[] = {"Denumire", "Cantitate", "Pret"};



    JButton pret = new JButton("Pret");
    JButton cant = new JButton("Cantitate");


    JButton add = new JButton("Adaugare");
    JButton delete = new JButton("Stergere");
    JButton edit = new JButton("Editare");
    
    JLabel label_filter = new JLabel("Sortare:");

    boolean price_sorted = false;
    boolean cant_sorted = false;


    public static String den = "", can = "", p = "";
    
    public App(){
        setSize(400,500);
        setResizable(false);
        setLayout(new BorderLayout());
        setTitle("Procesoare pentru calculator.");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        tableModel = new DefaultTableModel(data,col);

        table = new JTable(tableModel);
        table.setBounds(30, 40, 200, 300);
        table.setDefaultEditor(Object.class, null);
        JScrollPane scroll = new JScrollPane(table);


        add.addActionListener(new ActionListener(){ 
            @Override
            public void actionPerformed(ActionEvent e) {
                Add_Frame add = new Add_Frame(App.this);
                add.setVisible(true);

                tableModel.addRow(new Object[]{App.den,App.can,App.p});
                table.setModel(tableModel);

                data = new String[tableModel.getRowCount()][3];
                for (int i = 0; i < tableModel.getRowCount(); i++)
                    for (int j = 0; j < 3; j++)
                        data[i][j] = tableModel.getValueAt(i, j).toString();

            }            
        });

        delete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // System.out.println(table.getValueAt(table.getSelectedRow(),0));

                try {
                    System.out.println(table.getSelectedRow());
                    tableModel.removeRow(table.getSelectedRow());
                    table.setModel(tableModel);
                    data = new String[tableModel.getRowCount()][3];
                    for (int i = 0; i < tableModel.getRowCount(); i++)
                        for (int j = 0; j < 3; j++)
                            data[i][j] = tableModel.getValueAt(i, j).toString();
                    
                } catch (Exception err) {
                    System.out.println(err.getMessage());
                }
            }
            
        });

        edit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                System.out.println(table.getValueAt(table.getSelectedRow(),0));


                Edit_Frame frame = new Edit_Frame(App.this, table.getValueAt(table.getSelectedRow(), 0).toString(), table.getValueAt(table.getSelectedRow(), 1).toString(), table.getValueAt(table.getSelectedRow(), 2).toString());
                frame.setVisible(true);

                tableModel.setValueAt(App.den, table.getSelectedRow(), 0);
                tableModel.setValueAt(App.can, table.getSelectedRow(), 1);
                tableModel.setValueAt(App.p, table.getSelectedRow(), 2);
                table.setModel(tableModel);

                data = new String[tableModel.getRowCount()][3];
                for (int i = 0; i < tableModel.getRowCount(); i++)
                    for (int j = 0; j < 3; j++)
                        data[i][j] = tableModel.getValueAt(i, j).toString();


            }
        });

        pret.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(price_sorted == false){
                    tableModel.setRowCount(0);
                    java.util.Arrays.sort(data, (a, b) -> Integer.parseInt(a[2]) - Integer.parseInt(b[2]));
                    for (String[] row : data) {
                        tableModel.addRow(row);
                    }
                    table.setModel(tableModel);

                    price_sorted = true;
                }
                else{
                    tableModel.setRowCount(0);
                    java.util.Arrays.sort(data,  (a, b) -> Integer.parseInt(b[2]) - Integer.parseInt(a[2]));
                    for (String[] row : data) {
                        tableModel.addRow(row);
                    }
                    table.setModel(tableModel);
    
                    price_sorted = false;
                }
            }
        });

        cant.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if(cant_sorted == false){
                    tableModel.setRowCount(0);
                    java.util.Arrays.sort(data, (a, b) -> Integer.parseInt(a[1]) - Integer.parseInt(b[1]));
                    for (String[] row : data) {
                        tableModel.addRow(row);
                    }
                    table.setModel(tableModel);

                    cant_sorted = true;
                }
                else{
                    tableModel.setRowCount(0);
                    java.util.Arrays.sort(data,  (a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));
                    for (String[] row : data) {
                        tableModel.addRow(row);
                    }
                    table.setModel(tableModel);
    
                    cant_sorted = false;
                }
            }
            
        });


        Panel filter = new Panel();
        filter.add(label_filter);
        filter.add(pret);
        filter.add(cant);


        Panel editare = new Panel();
        editare.add(add);
        editare.add(delete);
        editare.add(edit);
        

        add(filter, BorderLayout.NORTH);   
        add(editare, BorderLayout.SOUTH);   
        add(scroll, BorderLayout.CENTER);


    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override 
            public void run(){
                App app = new App();
                app.setVisible(true);
            }
        });
    }
}
