package MethodDemo;

import java.util.Arrays;

public class MethodDemo3 {
    public void method1(){
        System.out.println("This is a method1 and it is non static");

    }

    public static void main(String[] args) {
        MethodDemo3 val = new MethodDemo3();

         val.method1();
        System.out.println(val.newMethod2(3));

        System.out.println(Arrays.toString(methodNew()));

        int[][] numbers ={{3,5,7},{34,56,9}};

        System.out.println(Arrays.deepToString(val.newMethod1(numbers)));
    }
    public static String[] methodNew(){
        String[] langs = {"Phython", "Java"};
        return langs;
    }
    public int[][] newMethod1(int[][] arg){
        return  arg;
    }

    boolean newMethod2(int x){
        return true;
    }
}
