package SPRM.com;

import java.sql.*;

public class JobDAO
{
    public int getJobCount()
    {
        int count = 0;

        try
        {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT COUNT(*) FROM JobOpening "
                       + "WHERE job_status='Open'";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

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