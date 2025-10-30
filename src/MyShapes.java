import java.awt.*;
import java.awt.event.*;

public class MyShapes extends Frame implements ActionListener {

    Button closeButton;

    MyShapes() {
        setTitle("My shapes");
        setSize(400, 400);
        setLayout(null);
        setBackground(Color.white);

        // Red X button
        closeButton = new Button("X");
        closeButton.setBackground(Color.red);
        closeButton.setForeground(Color.white);
        closeButton.setFont(new Font("Arial", Font.BOLD, 20));
        closeButton.setBounds(330, 50, 50, 40); // position of X button
        closeButton.addActionListener(this);
        add(closeButton);

        setVisible(true);

        // Close by clicking window X (system)
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == closeButton) {
            dispose(); // close window
        }
    }

    public void paint(Graphics g) {
        // Rectangle border
        g.setColor(new Color(150, 75, 0)); // brown
        g.drawRect(50, 80, 300, 250);

        // Title text
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("My shapes", 70, 100);

        // Face outline
        g.drawOval(130, 150, 140, 140);

        // Eyes
        g.setColor(new Color(150, 75, 0));
        g.fillOval(165, 190, 25, 25);
        g.fillOval(210, 190, 25, 25);

        // Smile
        g.setColor(Color.orange);
        g.drawArc(170, 220, 60, 40, 180, 180);
    }

    public static void main(String[] args) {
        new MyShapes();
    }
}
