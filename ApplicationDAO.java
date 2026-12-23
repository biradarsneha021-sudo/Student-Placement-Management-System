package SPRM.com;

import java.sql.*;

public class ApplicationDAO
{
    public int getAppliedCompanies(int studentId)
    {
        int count = 0;

        try
        {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT COUNT(DISTINCT j.company_id) " +
                "FROM JobApplication a " +
                "JOIN JobOpening j ON a.job_id=j.job_id " +
                "WHERE a.student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                count = rs.getInt(1);
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        return count;
    }
}