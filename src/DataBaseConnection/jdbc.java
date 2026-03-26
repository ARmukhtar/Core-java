package DataBaseConnection;
import java.sql.*;



public class jdbc {
    public static void main(String[] args) throws Exception {

//inserting records from the database
    String url="jdbc:mysql://LocaLhost:3306/studentdetails";
    String uname="root";
    String pass = "qsma";
//     String query1 = "select id, student_name, city from student_table";
    //String query = "select id, student_name from student_table";
    String query3 = "select * from student_table";
    Class.forName("java.sql.Driver");

    Connection con = DriverManager.getConnection(url, uname, pass);
    Statement st = con. createStatement();
    ResultSet rs = st. executeQuery(query3);
//     rs. next();
//    String info = rs. getInt(1) +":" + rs. getString(2);
//     System.out.println(info);
//     rs.next();
//    String info1 = rs.getInt(1) + ":" + rs.getString(2);
//     System.out.println(info1);

        while (rs.next()){
            String info = rs.getInt(1)+":"+rs.getString(2)
                    +"->"+rs.getString(3)+"->"+rs.getString(4)
                    +"->"+rs.getString(5);
            System.out.println(info);
        }
 }
}