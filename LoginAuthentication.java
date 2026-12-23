import java.awt.*;
import java.awt.event.*;

public class LoginAuthentication extends Frame implements ActionListener {

    TextField usernameField;
    TextField passwordField;
    Button loginButton;
    Button resetButton;
    Label messageLabel;

    String[] usernames = {"admin", "student", "user"};
    String[] passwords = {"admin123", "student123", "user123"};

    public LoginAuthentication() {

        setTitle("Login Authentication System");
        setSize(500, 300);
        setLayout(new BorderLayout(10, 10));

        // Title
        Label title = new Label(
            "LOGIN AUTHENTICATION SYSTEM",
            Label.CENTER
        );
        add(title, BorderLayout.NORTH);

        // Username and password fields
        Panel formPanel = new Panel();
        formPanel.setLayout(new GridLayout(2, 2, 10, 10));

        formPanel.add(new Label("Username:"));
        usernameField = new TextField();
        formPanel.add(usernameField);

        formPanel.add(new Label("Password:"));
        passwordField = new TextField();
        passwordField.setEchoChar('*');
        formPanel.add(passwordField);

        add(formPanel, BorderLayout.CENTER);

        // Buttons
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new FlowLayout());

        loginButton = new Button("Login");
        resetButton = new Button("Reset");

        buttonPanel.add(loginButton);
        buttonPanel.add(resetButton);

        // Message
        messageLabel = new Label(
            "Enter username and password",
            Label.CENTER
        );

        // Bottom panel
        Panel bottomPanel = new Panel();
        bottomPanel.setLayout(new GridLayout(2, 1));

        bottomPanel.add(buttonPanel);
        bottomPanel.add(messageLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        // Events
        loginButton.addActionListener(this);
        resetButton.addActionListener(this);
        passwordField.addActionListener(this);

        // Close button
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void checkLogin() {

        String username = usernameField.getText();
        String password = passwordField.getText();

        boolean valid = false;

        for (int i = 0; i < usernames.length; i++) {

            if (username.equals(usernames[i]) &&
                password.equals(passwords[i])) {

                valid = true;
                break;
            }
        }

        if (valid) {
            messageLabel.setText("Login Successful!");
        } else {
            messageLabel.setText(
                "Invalid Username or Password"
            );
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton ||
            e.getSource() == passwordField) {

            checkLogin();

        } else if (e.getSource() == resetButton) {

            usernameField.setText("");
            passwordField.setText("");

            messageLabel.setText(
                "Enter username and password"
            );
        }
    }

    public static void main(String[] args) {
        new LoginAuthentication();
    }
}