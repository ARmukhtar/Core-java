package OOPpackage.InheritanceDemo;


// Inheritance

// 5. types of inheritance (single level, multilevel,multiple, hierarchical and hybrid)
//hybrid is morethan one type of inheritances

// note : the object of a subclass (child class) is also an object of a superclass (parent class).


// super class or parent class or base class


class FirstComputer{
    static int x = 5;

    static int add(int x, int y){
        return x+y;
    }
    static int sub(int x, int y){
        return x-y;
    }

}

// Before Inheritance

//class secondCompute{
//    static int add(int x, int y){
//        return x+y;
//    }
//    static int sub(int x, int y){
//        return x-y;
//    }
//    static int mul(int x, int y){
//        return x*y;
//    }
//    static double div(double x, int y){
//        return x/y;
//    }
//}

// Subclass or child class or derived class

// single level inheritance (one parent and one child class)

class SecondCompute extends FirstComputer{
      public static int mul(int x, int y){
        return x*y;
    }
    static double div(double x, int y){
        return x/y;
    }
}




public class InheritanceDemo1 {

    public static void main(String[] args) {
//        System.out.println(FirstComputer.add(34,45));
//        System.out.println(SecondCompute.);
    }
}
