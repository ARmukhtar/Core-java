package DataBaseConnection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

class Student{
    int id ;
    String name;
    String age;
    String gender;
    String city;

    @Override
    public String toString() {
        return "Student{" +
                "age='" + age + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}

class StudentDao{
    String url = "jdbc:mysql://localhost:3306/studentdetails";
    String uname = "root";
    String pass = "qsma";

    // to get a particular student

    public Student getStudent(int id) throws Exception{
        Student s = new Student();

        s.id = id;

        String query1 = "select student_name from student_table where id = "+id;

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query1);

        rs.next();

        String name = rs.getString(1);
        String age = rs.getString(2);

        s.name = name;
        s.age = age;

        return s;

    }

    // to get all the students

    public List<Student> getStudents() throws Exception{
        List<Student> students = new ArrayList<>();

        String query1 = "select id,student_name,age from student_table";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query1);

       while(rs.next()){
           // rs.next();
           Student s = new Student();
           int id = rs.getInt(1);
           String name = rs.getString(2);
           String age = rs.getString(3);
           s.id= id;
           s.name=name;
           s.age = age;

           students.add(s);

       }
       return students;
    }
}








public class DaoDemo1 {
    public static void main(String[] args) throws Exception{
        StudentDao sd = new StudentDao();
//
//        Student s1 = sd.getStudent(5);
//
//        System.out.println(s1.name);

        List<Student> students = sd.getStudents();
        System.out.println(students);

        students.forEach(n-> System.out.println(n.name+"->"+n.age));

        /*for (Student s:students){
            System.out.println(s.id+":"+s.name);
            System.out.println(s);
        }*/

    }
}
