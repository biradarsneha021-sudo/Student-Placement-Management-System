package SPRM.com;

public class Student
{
    int student_id;
    String student_name;
    String email;
    String password;
    String phone;
    String qualification;
    double percentage;
    String skills;
    String address;

    public Student(String student_name, String email,
                   String password, String phone,
                   String qualification, double percentage,
                   String skills, String address)
    {
        this.student_name = student_name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.qualification = qualification;
        this.percentage = percentage;
        this.skills = skills;
        this.address = address;
    }

    public int getStudent_id()
    {
        return student_id;
    }

    public void setStudent_id(int student_id)
    {
        this.student_id = student_id;
    }

    public String getStudent_name()
    {
        return student_name;
    }

    public String getEmail()
    {
        return email;
    }

    public String getPassword()
    {
        return password;
    }

    public String getPhone()
    {
        return phone;
    }

    public String getQualification()
    {
        return qualification;
    }

    public double getPercentage()
    {
        return percentage;
    }

    public String getSkills()
    {
        return skills;
    }

    public String getAddress()
    {
        return address;
    }
}