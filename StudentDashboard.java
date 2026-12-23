package SPRM.com;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentDashboard extends JFrame
{
    int studentId;

    JLabel nameLabel;
    JLabel percentageLabel;
    JLabel jobsLabel;
    JLabel companiesLabel;

    StudentDAO studentDAO = new StudentDAO();

    JobDAO jobDAO = new JobDAO();

    ApplicationDAO applicationDAO = new ApplicationDAO();

    public StudentDashboard(int studentId)
    {
        this.studentId = studentId;

        setTitle("Student Dashboard");

        setSize(900,600);

        setLayout(new BorderLayout());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Header

        JPanel header = new JPanel();

        header.setBackground(new Color(30,70,120));

        JLabel title = new JLabel("STUDENT DASHBOARD");

        title.setForeground(Color.WHITE);

        title.setFont(new Font("Arial",Font.BOLD,25));

        header.add(title);

        add(header,BorderLayout.NORTH);

        // Main Panel

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new GridLayout(2,2,20,20));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30,30,30,30));

        // Student Profile

        JPanel profilePanel = new JPanel();

        profilePanel.setLayout(new GridLayout(3,1));

        profilePanel.setBackground(Color.CYAN);

        profilePanel.add(new JLabel("STUDENT PROFILE"));

        nameLabel = new JLabel();

        percentageLabel = new JLabel();

        profilePanel.add(nameLabel);

        profilePanel.add(percentageLabel);

        // Job Opening

        JPanel jobPanel = new JPanel();

        jobPanel.setLayout(new GridLayout(2,1));

        jobPanel.setBackground(Color.ORANGE);

        jobPanel.add(new JLabel("JOB OPENINGS"));

        jobsLabel = new JLabel();

        jobPanel.add(jobsLabel);

        // Companies Applied

        JPanel companyPanel = new JPanel();

        companyPanel.setLayout(new GridLayout(2,1));

        companyPanel.setBackground(Color.PINK);

        companyPanel.add(new JLabel("COMPANIES APPLIED"));

        companiesLabel = new JLabel();

        companyPanel.add(companiesLabel);

        // Add Panels

        mainPanel.add(profilePanel);

        mainPanel.add(jobPanel);

        mainPanel.add(companyPanel);

        add(mainPanel,BorderLayout.CENTER);

        // Load Dashboard Data

        loadDashboardData();

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void loadDashboardData()
    {
        try
        {
            // Student Details

            ResultSet rs =
                studentDAO.getStudentDetails(studentId);

            if(rs.next())
            {
                String name = rs.getString("student_name");

                nameLabel.setText("Name: " + name);

                // Profile Percentage

                int totalFields = 6;

                int completedFields = 0;

                String[] fields =
                {
                    rs.getString("student_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("qualification"),
                    rs.getString("skills"),
                    rs.getString("address")
                };

                for(String field : fields)
                {
                    if(field != null && !field.trim().isEmpty())
                    {
                        completedFields++;
                    }
                }

                int percentage =
                    (completedFields * 100) / totalFields;

                percentageLabel.setText(
                    "Profile Completion: " + percentage + "%"
                );
            }

            // Job Openings

            int jobCount = jobDAO.getJobCount();

            jobsLabel.setText(
                "Available Jobs: " + jobCount
            );

            // Companies Applied

            int applied =
                applicationDAO.getAppliedCompanies(studentId);

            companiesLabel.setText(
                "Total Companies Applied: " + applied
            );

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}