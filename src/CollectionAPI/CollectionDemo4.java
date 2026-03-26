package CollectionAPI;

import java.util.Arrays;
import java.util.List;

public class CollectionDemo4 {
    // define some methods that will accept list of different type as an argument.
    // define some methods that will return list of differrnt type.

    public static List<String> langs(){
        List<String> stacks = Arrays.asList("Java", "Phython", "Kotlin");

        return stacks;

    }

    public static void fruit(List<String> str){
        for (String val: str){
            System.out.println(val);
        }
    }
    public static List<String> myFruits(List<String> str){
        return str;

    }

    public static List<Student> students(){
        List<Student> allStudents = Arrays.asList(new Student("john",23,72),
                                                  new Student("john",23,72),
                                                  new Student("john",23,72));
             return allStudents;

    }

    public static void main(String[] args) {
        System.out.println(langs());

        List<String> allFruits = Arrays.asList("apple","orange","banana");

        // Fruits(allFruits)

        System.out.println(students());

        System.out.println(myFruits(allFruits));
    }
}
