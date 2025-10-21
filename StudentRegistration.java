import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class StudentRegistration extends JFrame implements ActionListener {

    // Form components
    private JTextField nameField, emailField, courseField, phoneField;
    private JPasswordField passwordField;
    private JButton registerButton, resetButton;

    // Constructor
    public StudentRegistration() {
        setTitle("Student Registration Form");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(100, 20, 300, 30);
        add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 100, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(180, 80, 200, 25);
        add(nameField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 120, 100, 25);
        add(emailLabel);
        emailField = new JTextField();
        emailField.setBounds(180, 120, 200, 25);
        add(emailField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(50, 160, 100, 25);
        add(courseLabel);
        courseField = new JTextField();
        courseField.setBounds(180, 160, 200, 25);
        add(courseField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 200, 100, 25);
        add(phoneLabel);
        phoneField = new JTextField();
        phoneField.setBounds(180, 200, 200, 25);
        add(phoneField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 240, 100, 25);
        add(passwordLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(180, 240, 200, 25);
        add(passwordField);

        registerButton = new JButton("Register");
        registerButton.setBounds(100, 300, 120, 30);
        registerButton.addActionListener(this);
        add(registerButton);

        resetButton = new JButton("Reset");
        resetButton.setBounds(250, 300, 120, 30);
        resetButton.addActionListener(this);
        add(resetButton);
    }

    // Action handler
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String course = courseField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = new String(passwordField.getPassword());

            // Basic validation
            if (name.isEmpty() || email.isEmpty() || course.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }
            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(this, "Invalid email address!");
                return;
            }
            if (phone.length() != 10 || !phone.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Enter a valid 10-digit phone number!");
                return;
            }

            // Database insertion
            try {
                Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", "root", "abc123");
                PreparedStatement pstmt = conn.prepareStatement(
                    "INSERT INTO students (name, email, course, phone, password) VALUES (?, ?, ?, ?, ?)");
                
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, course);
                pstmt.setString(4, phone);
                pstmt.setString(5, password);

                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                conn.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }

        } else if (e.getSource() == resetButton) {
            nameField.setText("");
            emailField.setText("");
            courseField.setText("");
            phoneField.setText("");
            passwordField.setText("");
        }
    }

    // Main method
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
        } catch (Exception e) {
            System.out.println(e);
        }
        StudentRegistration frame = new StudentRegistration();
        frame.setVisible(true);
    }
}
