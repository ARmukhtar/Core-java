package DataBaseConnection;


class TestName{
    static {
        System.out.println("static block code");
    }

    //Instance block
    {
        System.out.println("Instance block of code");
    }
}
public class HowForNameWork {

    public static void main(String[] args) throws ClassNotFoundException {
        //new TestName();

        Class.forName("DataBaseConnection.TestName");
    }
}
