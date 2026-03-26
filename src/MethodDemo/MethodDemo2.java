package MethodDemo;

public class MethodDemo2 {
    // 2. Parameterized method which are static or non-static

    public static void method1(int x){
        System.out.println("Hello first param method with int:"+x);

    }

    public static void method2(String  val){
        System.out.println("Hello second param method with string");
    }
    public static void method3(int x, float y){
        method2("name");
        System.out.println("Hello third param method with int and float");
    }
    public static int method4(int x, int y){
        return x +y;
    }

    public static void main(String[] args) {
//        method1(12);
//        method2("Hello");
//        method3(3,4.5f);

//        System.out.println(MethodDemo2.method4(12,7));

        MethodDemo2 var = new MethodDemo2();
        var.helloMethod("James",21);
    }
    void helloMethod(String name, int age){
        System.out.println("The name "+name+" and the age is "+age);
    }
}
