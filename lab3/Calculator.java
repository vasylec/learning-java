import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame {

    private JTextField textField1;
    private JTextField textField2;
    private JLabel resultLabel;
    private JButton addButton;
    private JButton resetButton;

    public Calculator() {
        setTitle("Calculator Simplu");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));

        textField1 = new JTextField();
        textField2 = new JTextField();
        resultLabel = new JLabel("Rezultatul: ");
        addButton = new JButton("Adună");
        resetButton = new JButton("Resetează");

        add(new JLabel("Număr 1:"));
        add(textField1);
        add(new JLabel("Număr 2:"));
        add(textField2);
        add(addButton);
        add(resetButton);
        add(resultLabel);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(textField1.getText());
                    double num2 = Double.parseDouble(textField2.getText());
                    double sum = num1 + num2;
                    resultLabel.setText("Rezultatul: " + sum);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Rezultatul: Introduceți numere valide!");
                }
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField1.setText("");
                textField2.setText("");
                resultLabel.setText("Rezultatul: ");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Calculator frame = new Calculator();
            frame.setVisible(true);
        });
    }
}
