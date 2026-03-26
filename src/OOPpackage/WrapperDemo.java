package OOPpackage;



public class WrapperDemo {
    public static void main(String[] args) {
        // Wrapper class

        double val = 12.0;

        int v =(int) val;

        // int , float , double

        Integer val1 = Integer.valueOf(v); // Boxing or Wrapping ( converting primitive type to a reference type)
//        System.out.println(val1);
        int val2 = val1. intValue(); // Unboxing or wrapping ( converting reference type to primitive type)

        int num = 15;

        Integer num1 = num; // autoboxing or autowrapping

        int num3 = num1; // autounboxing or autounwrapping

        System.out.println(num3);


        // Note: integer class is a wrapper class for primitive type int.

        // Float -> float
        // Double -> double
        // Byte -> byte
        // Boolean -> boolean







    }

}
