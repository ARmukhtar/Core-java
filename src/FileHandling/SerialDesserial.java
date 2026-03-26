package FileHandling;

import java.io.*;

class Student implements Serializable{
    // private static final Long serialVersionUID = 2L;

    private String name;
    private int age;
    private transient String gender;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Student() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}

public class SerialDesserial {
    public static void main(String[] args) throws Exception {


        Student s1 = new Student("Kola", 32);
//    Student s1 = new Student();
//    s1.setName("David")
//    s1.setAge(21);

//        System.out.println(s1);
        s1.setGender("Male");
        System.out.println(s1.getGender());

        File file2 = new File("C:\\Users\\subomi\\Desktop\\Java File Handing\\file2.txt");
        FileOutputStream fos = new FileOutputStream(file2);
        ObjectOutputStream os = new ObjectOutputStream(fos);
        os.writeObject(s1); // For serialization
        System.out.println("The student object has been serialized successfully");

//
//        FileInputStream fis = new FileInputStream(file2);
//        ObjectInputStream is = new ObjectInputStream(fis);
//        Student s2 = (Student) os.readObject();
//        System.out.println(s2.getGender());
//        System.out.println(s2.getName());
//        System.out.println(s2);






    }

}
