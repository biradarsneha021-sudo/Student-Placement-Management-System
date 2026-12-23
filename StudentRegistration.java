package SPRM.com;

import javax.swing.*;
import java.awt.*;
import SPRM.com.style.StudentStyle;

public class StudentRegistration extends JFrame
{
    JTextField nameField, emailField, phoneField;
    JTextField qualificationField, percentageField;
    JTextField skillsField, addressField;

    JPasswordField passwordField;

    JButton registerButton, loginButton;

    StudentDAO dao = new StudentDAO();

    public StudentRegistration()
    {
        setTitle("Student Registration");

        setSize(500,650);

        setLayout(new GridLayout(9,2,50,25));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        nameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        phoneField = new JTextField();

        qualificationField = new JTextField();
        percentageField = new JTextField();

        skillsField = new JTextField();
        addressField = new JTextField();

        registerButton = new JButton("Register");
        loginButton = new JButton("Login");

        add(new JLabel("Student Name"));
        add(nameField);

        add(new JLabel("Email"));
        add(emailField);

        add(new JLabel("Password"));
        add(passwordField);

        add(new JLabel("Phone"));
        add(phoneField);

        add(new JLabel("Qualification"));
        add(qualificationField);

        add(new JLabel("Percentage"));
        add(percentageField);

        add(new JLabel("Skills"));
        add(skillsField);

        add(new JLabel("Address"));
        add(addressField);

        add(registerButton);
        add(loginButton);

        registerButton.addActionListener(e -> register());

        loginButton.addActionListener(e ->
        {
            new StudentLogin();
            dispose();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void register()
    {
        try
        {
            Student s = new Student(
                nameField.getText(),
                emailField.getText(),
                new String(passwordField.getPassword()),
                phoneField.getText(),
                qualificationField.getText(),
                Double.parseDouble(percentageField.getText()),
                skillsField.getText(),
                addressField.getText()
            );

            if(s.getStudent_name().isEmpty() ||
               s.getEmail().isEmpty() ||
               s.getPassword().isEmpty())
            {
                JOptionPane.showMessageDialog(this,
                    "Please fill all required fields");

                return;
            }

            if(s.getPercentage() < 0 || s.getPercentage() > 100)
            {
                JOptionPane.showMessageDialog(this,
                    "Enter percentage between 0 and 100");

                return;
            }

            boolean result = dao.registerStudent(s);

            if(result)
            {
                JOptionPane.showMessageDialog(this,
                    "Registration Successful!");

                new StudentLogin();

                dispose();
            }
            else
            {
                JOptionPane.showMessageDialog(this,
                    "Registration Failed!");
            }

        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this,
                "Enter a valid percentage");
        }
    }

    public static void main(String[] args)
    {
        new StudentRegistration();
    }
}