import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CelsiusConverter {
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("Celsius Converter");

        // Create a label for Celsius input
        JLabel celsiusLabel = new JLabel("Celsius:");
        celsiusLabel.setBounds(20, 20, 100, 30);
        
        // Create a text field for input
        JTextField celsiusField = new JTextField();
        celsiusField.setBounds(100, 20, 150, 30);
        
        // Create a label for the output Fahrenheit
        JLabel fahrenheitLabel = new JLabel("Fahrenheit:");
        fahrenheitLabel.setBounds(20, 80, 100, 30);
        
        // Create a label to display the result
        JLabel resultLabel = new JLabel("");
        resultLabel.setBounds(100, 80, 150, 30);
        
        // Create a button to perform the conversion
        JButton convertButton = new JButton("Convert");
        convertButton.setBounds(100, 140, 100, 30);
        
        // Add action listener to the button
        convertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double celsius = Double.parseDouble(celsiusField.getText());
                    double fahrenheit = (celsius * 9/5) + 32;
                    resultLabel.setText(String.format("%.2f °F", fahrenheit));
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid Input");
                }
            }
        });
        
        // Add components to the frame
        frame.add(celsiusLabel);
        frame.add(celsiusField);
        frame.add(fahrenheitLabel);
        frame.add(resultLabel);
        frame.add(convertButton);
        
        // Set frame properties
        frame.setSize(300, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
