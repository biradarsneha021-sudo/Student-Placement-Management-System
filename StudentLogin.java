package SPRM.com;

import javax.swing.*;
import java.awt.*;

public class StudentLogin extends JFrame
{
    JTextField emailField;

    JPasswordField passwordField;

    JButton loginButton, registerButton;

    StudentDAO dao = new StudentDAO();

    public StudentLogin()
    {
        setTitle("Student Login");

        setSize(400,300);

        setLayout(new GridLayout(3,2,10,10));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        emailField = new JTextField();

        passwordField = new JPasswordField();

        loginButton = new JButton("Login");

        registerButton = new JButton("Register");

        add(new JLabel("Email"));

        add(emailField);

        add(new JLabel("Password"));

        add(passwordField);

        add(loginButton);

        add(registerButton);

        loginButton.addActionListener(e -> login());

        registerButton.addActionListener(e ->
        {
            new StudentRegistration();
            dispose();
        });

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void login()
    {
        String email = emailField.getText();

        String password =
            new String(passwordField.getPassword());

        int studentId = dao.loginStudent(email,password);

        if(studentId != -1)
        {
            JOptionPane.showMessageDialog(this,
                "Login Successful!");

            new StudentDashboard(studentId);

            dispose();
        }
        else
        {
            JOptionPane.showMessageDialog(this,
                "Invalid Email or Password");
        }
    }
}