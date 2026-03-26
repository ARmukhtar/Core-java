package MethodDemo;

public class MethodDemo5 {
    // Polymorphism
    //  means many forms, that is when something appear in many ways

//    (2 type)
//    1. Static or compile time polymorphism (example is method overloading and constructor overloading)
//    2. Dynamic or run time polymorphism (method overridden and dynamic method dispatch)


    // Method overloading (this is when the same method is being used for different task)

    static float projectMethod1(int num1, float num2){
        return num1 + num2;

    }
    static int projectMethod1(int s1, int s2){
        return s1 +s2;

    }

    static int projectMethod1(int num1, int num2,int num3){
        return num1+num2+num3;
    }

    static double projectMethod1(int num1, long num2){
        return num1+num2;
    }

    static String projectMethod1(int num1){
        return "My age is "+num1;
    }

    public static void main(String[] args) {
        System.out.println(projectMethod1(54));

        String name ="King";

        System.out.println(MethodDemo5.projectMethod1(4,5));
        System.out.println(MethodDemo5.projectMethod1(7,5));
    }




}
