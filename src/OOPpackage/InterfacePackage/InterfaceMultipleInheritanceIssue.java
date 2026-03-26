package OOPpackage.InterfacePackage;

interface FirstInterface{
    int val = 12; // public static final

    default  void show(){
        System.out.println("This is a method in the first interface");
    }

}

interface SecondInterface {
    int val = 12;
    default void show(){
        System.out.println("This is a method in the second interface");
    }
}

class MyNewDemo implements FirstInterface,SecondInterface{
//    static int val = 18;

    public void show(){
        FirstInterface.super.show();
        SecondInterface.super.show();

    }
}

public class InterfaceMultipleInheritanceIssue {
    public static void main(String[] args) {
        MyNewDemo d = new MyNewDemo();
        d.show();

//        System.out.println(FirstInterface.val);
//        System.out.println(MyNewDemo.val);


    }
}
