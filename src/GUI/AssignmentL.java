package GUI;



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Scanner;

class Student{
    int id ;
    String name;
    String age;
    String gender;
    String city;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", gender='" + gender + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}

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

//        System.out.println("Object was added successfully");
    }

}

class Info extends JFrame {
    JLabel lName,lAge,lGender,lCity,l2;
    JTextField fName, fAge,fGender,fCity;
    JButton b1;

    public Info()  {
        lName = new JLabel("Name");
        lAge = new JLabel("Age");
        lGender = new JLabel("Gender");
        lCity = new JLabel("City");
        l2 = new JLabel(" ");

        fName = new JTextField(20);
        fAge = new JTextField(20);
        fGender = new JTextField(20);
        fCity = new JTextField(20);


        b1 = new JButton("Click");
        add(lName);
        add(fName);
        add(lAge);
        add(fAge);
        add(lGender);
        add(fGender);
        add(lCity);
        add(fCity);
        add(b1);
        add(l2);



        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Student s = new Student();
                s.name=fName.getText();
                s.age=fAge.getText();
                s.gender =fGender.getText();
                s.city = fCity.getText();
                l2.setText("Added Successfully");
                StudentDemo sd = new StudentDemo();
                try {
                    sd.addStudent(s);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        };

        b1.addActionListener(al);

        setLayout(new FlowLayout());
        setSize(300,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
public class AssignmentL {
    public static void main(String[] args) {
        new Info();
    }
}
