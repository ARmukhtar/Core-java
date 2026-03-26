package CollectionAPI;

import java.util.*;

class Student{
    String name;
    int age;
    int mark;

    public Student() {
    }

    public Student(String name, int age, int mark) {
        this.name = name;
        this.age = age;
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", mark=" + mark +
                '}';
    }
}

public class CollectionDemo2 {

    public static void main(String[] args) {
//        List<String> fruits = new ArrayList<>();

//        fruits.add("Apple");
//        fruits.add("Banana");
//        fruits.add("Orange");
//
        List<String> fruits = Arrays.asList("apple","banana","orange");

        System.out.println(fruits);


        for(String f : fruits){
            System.out.println(f);
        }

//        List<Student> students = Arrays.asList();
//        Student s1 = new Student ("john",24,72);
//        Student s2 = new Student("wale",28,69);
//        Student s3 = new Student("alex",31,82);
//        System.out.println(students);


//        List<Student> students = Arrays.asList();

//        System.out.println(students);


//        List<Student> students = Arrays.asList(s1,s2,s3);

//        System.out.println(students);

//        List<Student> students = new ArrayList<>();

//        students.add( new Student ("john",24,72));
//        students.add( new Student ("blessing",18,57));
//        students.add( new Student ("alexander",37,60));
//        students.add( new Student ("lovet",25,82));



//        System.out.println(students);
//        List<integer> val1 = new ArrayList<>();

//        for(Student st: students){
//            System.out.println(st);
//        }
    }
}
