package Assignment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

class Student{
    int id ;
    String firstName;
    String lastName;
    String MatricNo;
    double Test1 ;
    double Test2 ;
    double CA ;
    String Comment;


    }


class StudentDemo{
    String url = "jdbc:mysql://localhost:3306/GUI";
    String uname = "root";
    String pass = "qsma";

    public void addStudent(Student s1) throws Exception {

//        Student s = new Student();

        String query1 = "insert into StudentData values(?,?,?,?,?,?,?,?)";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        PreparedStatement st = con.prepareStatement(query1);

        st.setInt(1,s1.id);
        st.setString(2,s1.firstName);
        st.setString(3,s1.lastName);
        st.setString(4,s1.MatricNo);
        st.setDouble(5,s1.Test1);
        st.setDouble(6,s1.Test2);
        st.setDouble(7,s1.CA);
        st.setString(8,s1.Comment);


        st.executeUpdate();

//        System.out.println("Object was added successfully");
    }

}

class Info extends JFrame {
    JLabel lFirstName, lName,lMatric,lTest1,lTest2,l2;
    JTextField FirstName, fLastname,fMatric,fTest1,fTest2;
    JButton b1;

    public Info()  {
        lFirstName = new JLabel(" First Name");
        lName = new JLabel(" Last Name");
        lMatric = new JLabel("Matric No");
        lTest1 = new JLabel("Test 1");
        lTest2 = new JLabel("Test 2");
        l2 = new JLabel(" ");


        FirstName = new JTextField(20);
        fLastname = new JTextField(20);
        fMatric = new JTextField(20);
        fTest1 = new JTextField(20);
        fTest2 = new JTextField(20);


        b1 = new JButton("Push to the Database");
        add(lFirstName);
        add(FirstName);
        add(lName);
        add(fLastname);
        add(lMatric);
        add(fMatric);
        add(lTest1);
        add(fTest1);
        add(lTest2);
        add(fTest2);
        add(b1);
        add(l2);




        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Student s = new Student();
                s.firstName=FirstName.getText();
                s.lastName=fLastname.getText();
                s.MatricNo =fMatric.getText();
                s.Test1 = Double.parseDouble(fTest1.getText());
                s.Test2 = Double.parseDouble(fTest2.getText());
                double test1 = Double.parseDouble(fTest1.getText());
                double test2 = Double.parseDouble(fTest2.getText());
                s.CA = (test1 + test2)/2;
                double CA = (test1 + test2)/2;
                if(CA >=0 && CA<=11){
                    s.Comment = "Work Hard";
                } else if(CA >=11 && CA<=15){
                    s.Comment = "Need to improve";
                }
                else if(CA >=15 && CA<=19){
                    s.Comment = "Not bad";
                }
                else if(CA >= 20){
                    s.Comment = "On a good course";
                }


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
public class Exam3 {
    public static void main(String[] args) {
        new Info();
    }
}
