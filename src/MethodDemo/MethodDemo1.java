package MethodDemo;

public class MethodDemo1 {
//   A. classification based on parameter
//    1. non parameterized method
//    2. parameterized method
//    B. Classification based on instance of the class:
//    1. Static or class method (these are the method you can call directly using the class itself)
//    2. instance or non-static method (these are the methods you can call using the object of the class)



        // 1. non parameterized method which are static
        // note: when we use void , it means the method will not return anything, or we cannot use return keyword in the

    static void anyName(){
        System.out.println("This is my first method");
    }
    static int method1(){
        return 33;
    }

    public static String method2(){
        String name ="Alexander";
        return name;
    }
    public static int anotherMethod(){
        return 45;
    }

    public static void main(String[] args) {
        MethodDemo1.anyName();
        anyName();
        System.out.println(MethodDemo1.method1());
        System.out.println(MethodDemo1.method2());
        int num = MethodDemo1.anotherMethod();
        System.out.println(num);

        MethodDemo1 met = new MethodDemo1();

        met.method3();

    }
    public void method3(){
        System.out.println("Hello my new instance method");
    }

}
