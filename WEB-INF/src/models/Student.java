package models;

import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Student {
    private Integer studentId;
    private String name;
    private Integer age;
    private String college;
    private Float marks;

    public void updateStudent() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldb?user=root&password=1234");

            String query = "update students set name=?,college=?,age=?,marks=? where student_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, college);
            ps.setInt(3, age);
            ps.setFloat(4, marks);
            ps.setInt(5, studentId);

            ps.executeUpdate();

            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void fetchStudentInfo() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldb?user=root&password=1234");

            String query = "select * from students where student_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                name = rs.getString("name");
                age = rs.getInt("age");
                college = rs.getString("college");
                marks = rs.getFloat("marks");
            }

            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(Integer studentId) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldb?user=root&password=1234");
            
            String query = "delete from students where student_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ps.executeUpdate();
          
            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Student> collectAllStudents() {
        ArrayList<Student> students = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldb?user=root&password=1234");

            String query = "select * from students";
            
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Student s = new Student();

                s.studentId = rs.getInt("student_id");
                s.name = rs.getString("name");
                s.college = rs.getString("college");
                s.age = rs.getInt("age");
                s.marks = rs.getFloat("marks");

                students.add(s);
            }

            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }

        return students;
    }

    public void saveStudent() {
        try {   
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/schooldb?user=root&password=1234");

            String query = "insert into students (name,age,college,marks) value (?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, college);
            ps.setFloat(4, marks);

            ps.executeUpdate();

            con.close();
        } catch(SQLException|ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public Integer getStudentId() {
        return studentId;
    }
    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public String getCollege() {
        return college;
    }
    public void setCollege(String college) {
        this.college = college;
    }
    public Float getMarks() {
        return marks;
    }
    public void setMarks(Float marks) {
        this.marks = marks;
    }  

}