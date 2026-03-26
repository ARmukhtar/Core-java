package OOPpackage.AbstractDemo;

abstract class Tailor1{
    public void display(){
        System.out.println("Hello Abstract");
    }

    public abstract void display1();
}


// Note: it is not a must to have an abstract method inside an abstract class ,
// but it is a must to a must to have an abstract class before you can declare an abstract method


// Abstract method cannot be in an ordinary class

//class Tryme {
//    int v = 45;
//
//    abstract void hello(); // This cannot be here.
//}
// Concrete class (Any class that inherit an abstract class)

class Tailor2 extends Tailor1 {

    @Override
    public void display1() {
        System.out.println("Hello abstract method in tailor2");
    }
}

public class AbstractDemo1 {
    public static void main(String[] args) {
//        Tailor1 t = new Tailor1() ; // we cannot instantiate an abstract class

        Tailor2 t = new Tailor2();

        // Tailor1 t = new Tailor2();

        t.display1();
        t.display();
    }
}
