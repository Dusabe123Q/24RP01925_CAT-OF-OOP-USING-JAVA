import java.awt.*;
import java.awt.event.*;

public class AWTMenuPractice_QUESTION2_24RP01925 extends Frame implements ActionListener {
    MenuBar menuBar;
    Panel loginPanel, studentPanel;
    String regNumber = "24RP01925";
    String fullName = "Dusabe Marie Rose";

    public AWTMenuPractice_QUESTION2_24RP01925() {
        setTitle("AWT MENU Practice - Project_" + regNumber);
        setSize(500, 300);
        setLayout(new BorderLayout());

        // Menu bar setup
        menuBar = new MenuBar();
        Menu pagesMenu = new Menu("Pages");
        MenuItem loginItem = new MenuItem("Login");
        MenuItem studentItem = new MenuItem("Student");
        MenuItem logoutItem = new MenuItem("Logout");

        loginItem.addActionListener(this);
        studentItem.addActionListener(this);
        logoutItem.addActionListener(this);

        pagesMenu.add(loginItem);
        pagesMenu.add(studentItem);
        pagesMenu.add(logoutItem);
        menuBar.add(pagesMenu);
        menuBar.add(new Menu("Edit"));
        menuBar.add(new Menu("Help"));
        setMenuBar(menuBar);

        // Login Panel with layout
        loginPanel = new Panel(null);
        loginPanel.setBackground(new Color(230, 240, 255));

        Label title = new Label("LOGIN PAGE", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(150, 30, 200, 30);
        loginPanel.add(title);

        Label userLabel = new Label("Username:");
        userLabel.setBounds(80, 80, 80, 25);
        TextField userField = new TextField();
        userField.setBounds(180, 80, 180, 25);

        Label passLabel = new Label("Password:");
        passLabel.setBounds(80, 120, 80, 25);
        TextField passField = new TextField();
        passField.setEchoChar('*');
        passField.setBounds(180, 120, 180, 25);

        Button loginBtn = new Button("LOGIN");
        loginBtn.setBounds(180, 160, 80, 30);

        loginPanel.add(userLabel);
        loginPanel.add(userField);
        loginPanel.add(passLabel);
        loginPanel.add(passField);
        loginPanel.add(loginBtn);

        // Student Panel
        studentPanel = new Panel(new BorderLayout());
        studentPanel.setBackground(new Color(245, 255, 230));
        Label studentLabel = new Label(fullName + " - " + regNumber, Label.CENTER);
        studentLabel.setFont(new Font("Verdana", Font.BOLD, 18));
        studentPanel.add(studentLabel, BorderLayout.CENTER);

        add(loginPanel, BorderLayout.CENTER); // default view

        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        remove(loginPanel);
        remove(studentPanel);

        if (cmd.equals("Login")) {
            add(loginPanel, BorderLayout.CENTER);
        } else if (cmd.equals("Student")) {
            add(studentPanel, BorderLayout.CENTER);
        } else if (cmd.equals("Logout")) {
            System.exit(0);
        }

        validate();
        repaint();
    }

    public static void main(String[] args) {
        new AWTMenuPractice_QUESTION2_24RP01925();
    }
}
