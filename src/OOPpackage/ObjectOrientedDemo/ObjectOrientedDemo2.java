package OOPpackage.ObjectOrientedDemo;

// Constructor is a special method in a class which can help us to create the object of the class.
//Note, a default constructor will be given to you whether you create it or not.
// Note, Immediately you create an object of a class , the constructor will be called automatically.
public class ObjectOrientedDemo2 {

    int x;// instance varable or attribute or field or property
    static int y =25;

    // default constructor

    public ObjectOrientedDemo2(){
        System.out.println("I am a non param constuctor");
    }

    public ObjectOrientedDemo2(int x){
        System.out.println("This is a parametrized constructor with int");

    }
    public ObjectOrientedDemo2(String name ){
        System.out.println("This is a parametrized constructor with String param ");
    }

    public ObjectOrientedDemo2(int x, int y){
        System.out.println("This is a parametrized constructor with two parameters");
    }
    public void test(){
        System.out.println("This is a method in objectOrientedDemo2 class");
    }

    public static void test2(){
        System.out.println("This is a test2 method");
    }
    }
