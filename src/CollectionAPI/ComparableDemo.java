package CollectionAPI;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee>{

    private String name;
    private int age;
    private String city;

    public Employee(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public void show(){
        System.out.println("my name is "+this.name+"i am "+this.age+"And i am from "+this.city);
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                '}';
    }

    @Override
    public int compareTo(Employee e) {
        return (this.age < e.age)? -1:1;
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee("Paul", 21,"London");
        Employee e2 = new Employee("John", 34,"NewYork");
        Employee e3 = new Employee("Chris",18,"lagos");
        Employee e4 = new Employee("Banabas", 24,"London");

        List<Employee> list1 = new ArrayList<>();

        list1.add(e1);
        list1.add(e2);
        list1.add(e3);
        list1.add(e4);

        Collections.sort(list1);

        for(Employee e: list1){
            System.out.println(e);
        }

        for(Employee e : list1){
            System.out.println("My name is "+e.getName()+"I am "+e.getAge()+"years old and i came from "+e.getCity());
            e.show();
        }

    }
}
