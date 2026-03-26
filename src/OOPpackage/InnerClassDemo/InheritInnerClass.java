package OOPpackage.InnerClassDemo;


class Medical{
    public void method1(){
        System.out.println("Hello Method1");
    }

    class Nurse{
        public void my_nurse(){
            System.out.println("Hello Nurse Method");
        }
    }

    // Member Class can inherit member class

    class Lab extends Nurse{

    }

    static class Ward{
        public void my_ward(){
            System.out.println("Hello Ward method");
        }
    }

    // Member class can inherit static class But the reverse is not possible
    class Lab1 extends Ward{

    }

    // static class can inherit static class

    static class Appointment extends Ward{
        public  void my_doctor(){
            System.out.println("Hellooo doctor method");
        }

        static void admin (){
            System.out.println("This is an admin method");
        }
    }

}

class Reception extends Medical.Appointment{

}




public class InheritInnerClass
{
    public static void main(String[] args) {
        Medical md = new Medical();

        Medical.Nurse obj = md.new Nurse();

        obj.my_nurse();
//            Medical.Appointment.admin();
            Medical.Appointment apt = new Medical.Appointment();
//             apt.my_doctor();
//          apt.my_ward();
            Reception rc = new Reception();
//              rc.my_doctor();
//              Reception.admin();


    }
}
