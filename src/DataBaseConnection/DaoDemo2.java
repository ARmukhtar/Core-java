package DataBaseConnection;


import java.sql.*;
import java.util.Scanner;

class StudentDemo{
    String url = "jdbc:mysql://localhost:3306/studentdetails";
    String uname = "root";
    String pass = "qsma";

    public void addStudent(Student s1) throws Exception {

//        Student s = new Student();

        String query1 = "insert into student_table values(?,?,?,?,?)";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        PreparedStatement st = con.prepareStatement(query1);

        st.setInt(1,s1.id);
        st.setString(2,s1.name);
        st.setString(3,s1.age);
        st.setString(4,s1.gender);
        st.setString(5,s1.city);

        st.executeUpdate();

        System.out.println("Object was added successfully");
    }

}

public class DaoDemo2 {
    public static void main(String[] args) throws Exception {
        Student s = new Student();
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your ID: ");
        s.id = scan.nextInt();
        System.out.println("Enter your name: ");
        s.name= scan.next();
        System.out.println("Enter your age:");
        s.age = scan.next();
        System.out.println("Enter your city: ");
        s.city = scan.next();
        System.out.println("Enter your gender: ");
        s.gender = scan.next();

//
//        s.age = "23";
//        s.city = "london";
//        s.gender= "lion";

//        s.id = 130;
//        s.name= "ARM";
//        s.age = "23";
//        s.city = "london";
//        s.gender= "lion";

        StudentDemo sd= new StudentDemo();
        sd.addStudent(s);

//        System.out.println("Added Successfully");


    }


}
