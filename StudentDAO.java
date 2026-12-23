package SPRM.com;

import java.sql.*;

public class StudentDAO
{
    Connection con;

    public StudentDAO()
    {
        con = DBConnection.getConnection();
    }

    // Student Registration

    public boolean registerStudent(Student s)
    {
        boolean result = false;

        try
        {
            String sql = "INSERT INTO Student"
                    + "(student_name,email,password,phone,"
                    + "qualification,percentage,skills,address)"
                    + " VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getStudent_name());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPassword());
            ps.setString(4, s.getPhone());
            ps.setString(5, s.getQualification());
            ps.setDouble(6, s.getPercentage());
            ps.setString(7, s.getSkills());
            ps.setString(8, s.getAddress());

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                result = true;
            }

        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        return result;
    }

    // Student Login

    public int loginStudent(String email, String password)
    {
        int id = -1;

        try
        {
            String sql = "SELECT student_id FROM Student "
                       + "WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                id = rs.getInt("student_id");
            }

        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        return id;
    }

    // Fetch Student Details

    public ResultSet getStudentDetails(int id)
    {
        ResultSet rs = null;

        try
        {
            String sql = "SELECT * FROM Student WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            rs = ps.executeQuery();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        return rs;
    }
}