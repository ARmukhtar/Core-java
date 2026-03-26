package OOPpackage.InterfacePackage;


interface MyDemo1{
    void show();
}

public class InterfaceWithLambda {

    public static void main(String[] args) {
//        MyDemo1 dem = new MyDemo1() {
//            @Override
//            public void show() {
//                System.out.println("This is my method in anonymous interace again");
//            }
//        };
//
//        dem.show();

//        MyDemo1 dem = () -> System.out.println("Hello my method in anonymous interface again");
//
//        dem.show();

        MyDemo1 demo = () -> {
            System.out.println("Hello my method in lambda expression");
            System.out.println("Hello my method in lambda expression again");
            System.out.println("Hello my method in lambda expression again last time");
        };

        demo.show();


        // In summary, before you can implement a lambda expression, the interface must be a functional interface.

    }
}
