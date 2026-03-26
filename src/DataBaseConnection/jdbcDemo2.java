package DataBaseConnection;


import java.sql.*;

public class jdbcDemo2 {

    public static void main(String[] args) throws Exception {
        //inserting records from the database

        String url = "jdbc:mysql://localhost:3306/studentdetails";
        String uname = "root";
        String pass = "qsma";

        int id = 23;
        String name = "samuel";
        String age = "67";
        String gender ="M";
        String city ="alabama";

//        String query1 = "insert into student_table values(123,'samuel','99','56','chicago')";
        String query1 = "insert into student_table values(?,?,?,?,?)";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        //Statement st = con.createStatement();

        PreparedStatement st = con.prepareStatement(query1);

        st.setInt(1,id);
        st.setString(2,name);
        st.setString(3,age);
        st.setString(4,gender);
        st.setString(5,city);

        int num = st.executeUpdate();

        System.out.println("number of affected row/s: "+num);
    }
}
