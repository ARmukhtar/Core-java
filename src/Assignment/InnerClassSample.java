package Assignment;

class Apple{
    class Orange{
        public static void banana(){
            System.out.println("This is the static banana method inside inner orange class ");
        }
    }
    static class Berry{
        public static void pawpaw(){
            System.out.println("This is the static pawpaw method inside inner static berry class ");
        }
    }
}



public class InnerClassSample {
    public static void main(String[] args) {
//        Apple outer = new Apple();

        Apple.Orange.banana();


        Apple.Berry.pawpaw();
    }
}
