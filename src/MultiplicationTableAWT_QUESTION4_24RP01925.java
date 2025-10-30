import java.awt.*;
import java.awt.event.*;

public class MultiplicationTableAWT_QUESTION4_24RP01925 extends Frame implements ActionListener {
    TextField inputField;
    TextArea outputArea;
    Button displayButton;

    public MultiplicationTableAWT_QUESTION4_24RP01925() {
        setTitle("AWT Practice - Project_24RP01925");
        setSize(400, 400);
        setLayout(null); // Use absolute positioning for precise layout

        // Label for input
        Label prompt = new Label("Enter a number:");
        prompt.setFont(new Font("Arial", Font.BOLD, 14));
        prompt.setBounds(50, 50, 120, 30);
        add(prompt);

        // Input field
        inputField = new TextField();
        inputField.setBounds(180, 50, 100, 30);
        add(inputField);

        // Display button
        displayButton = new Button("DISPLAY");
        displayButton.setFont(new Font("Arial", Font.BOLD, 14));
        displayButton.setBackground(new Color(255, 204, 153)); // Light orange
        displayButton.setBounds(150, 100, 100, 35);
        add(displayButton);

        // Output area
        outputArea = new TextArea();
        outputArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        outputArea.setBackground(new Color(255, 230, 180)); // Orange-like background
        outputArea.setEditable(false);
        outputArea.setBounds(50, 160, 300, 180);
        add(outputArea);

        // Button action
        displayButton.addActionListener(this);

        // Window close behavior
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int num = Integer.parseInt(inputField.getText());
            outputArea.setText(""); // Clear previous output
            for (int i = 1; i <= 10; i++) {
                outputArea.append(num + " × " + i + " = " + (num * i) + "\n");
            }
        } catch (NumberFormatException ex) {
            outputArea.setText("Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        new MultiplicationTableAWT_QUESTION4_24RP01925();
    }
}
