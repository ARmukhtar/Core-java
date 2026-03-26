package OOPpackage.EncapsulationDemo;
//Fundamentals of OOP
// 1. Encapsulation
// 2. inheritance
// 3. Polymorphism
// 4. Abstraction


// Encapsulation (data binding) -> setter and getter or accessor and mutator

class Erudite{
    private String name;
    private int age;

    public void setName(String myName){
        this.name = myName;
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
}

public class EncapsulationDemo1 {
    public static void main(String[] args) {
        Erudite e1 = new Erudite();
        Erudite e2 = new Erudite();
        Erudite e3 = new Erudite();

//        e1.name = "John"

//        e1.age = 21;
//        e2.name = "Jack";
//        e2.age=24;


        e1.setName("Alexander");

//        System.out.println(e1.name);


        System.out.println(e1.getName());

        e1.setName("John");
        System.out.println(e1.getName());
        e2.setName("Alex");

        System.out.println(e2.getName());


















    }

}
