package OOPpackage.InterfacePackage;

interface MyDemo {
    void show();
    void show1();


}
//
//class Test implements  MyDemo{
//    @Override
//    public void show() {
//        System.out.println("This is a show in test class");
//    }
//
//
//}

public class AnonymousInterface {
    public static void main(String[] args) {
//        MyDemo dem1 = new MyDemo();
//        Test t1 = new Test();

        MyDemo dem1 = new MyDemo() {
            @Override
            public void show() {
                System.out.println("This is a show method in anonymous class");
            }

            @Override
            public void show1() {
                System.out.println("This is a show1 method in anonymous class");

            }
        };
        dem1.show();
        dem1.show1();
    }
}
