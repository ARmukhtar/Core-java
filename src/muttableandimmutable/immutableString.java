package muttableandimmutable;

public class immutableString {

    public static void main(String[] args) {
        // String is immuttable, that is unchangeable

         String name = "ridwan"; // (101) heap memory
        name = "alex"; //  (102)

        // Garbage collector
        // It is not changing from ridwan to alex, instead it is creating another object in the heap memory and as times goes on ,
        // the first object which is holding which is holding ridwan will be finished and be eligible for garbage collection.


        // Mutable string in java are stringBuffer and StringBuilder.

        StringBuffer st = new StringBuffer("Hello Ridwan");

        st = new StringBuffer("Hello Java");

        System.out.println(st);
    }
}
