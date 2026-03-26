package ModifierPackage;

class Method1{
    public void methodA(){
        System.out.println("Hello Method A in Method Class");
    }

    // We cannot override a final method

    public  final void methodB(){
        System.out.println("Hello final method B in Method Class");
    }
}
// We cannot inherit a final class
 final class Method2{
    public void method1(){
        System.out.println("Hello new Method  in Method Class");
    }

}

class Method3 extends Method1 {
    public void methodA(){
        System.out.println("Hello Method1 in Method1 Class");
    }
//    public void methodB(){
//        System.out.println("Hello Method1 in Method1 Class");
//    }

}



public class FinalKeyDemo {
    public static void main(String[] args) {
        // We cannot assign  new value to a final variable

        final int num = 7;

        // num = 23;

        final int val;

        val = 34;

        // val = 65;
    }
}
