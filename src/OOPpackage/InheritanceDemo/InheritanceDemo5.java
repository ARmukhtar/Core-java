package OOPpackage.InheritanceDemo;

// Method overridden
//Object

class test1{
    public void display(){
        System.out.println("Hello display in test 1");
    }

    public void show(){
        System.out.println("Hello show method in test1 class");
    }

    public void newShow(){
        System.out.println("Hello show method in test1 class");
    }
}

class test2 extends test1{

    public void display(){
        System.out.println("Hello display in test2 class");
    }

    public void show(){
        super.show();
        System.out.println("Hello show method in test2 class");
    }
}

public class InheritanceDemo5 {
    public static void main(String[] args) {
        test2 t = new test2();
        t.show();
        t.display();

//        object obj new object();
    }
}
