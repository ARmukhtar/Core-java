package OOPpackage.ObjectOrientedDemo;

public class ObjectOrientedDemo4 {
    String name;
    int age;
    int level;

    public ObjectOrientedDemo4(){
        System.out.println("Hello non param construction");

    }
    public ObjectOrientedDemo4(String myName, int age){
        this.name = myName;
        this.age = age;


    }
    public ObjectOrientedDemo4(String name, int age, int level){
        this.name = name;
        this.age = age;
        this.level = level;
    }
    public void show(){
        System.out.println("My name is "+this.name.toUpperCase()+" i am"+this.age);
    }
    public void show1(){
        System.out.println("My name is "+this.name.toUpperCase()+" i am"+this.age+" i am in "+this.level+" level");
    }
}
