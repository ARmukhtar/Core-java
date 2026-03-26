package OOPpackage.InheritanceDemo;


//Access and Non Access modifiers:
//Access modifiers:
// 1. for class, we have default, public
//2. for methods, attributes and constructors, we have public, default, private and protected
//
//Non Access modifiers:
//        1. for class(abstract, final): when you use abstract keyword with a class, that meons
//you cannot create the object of the class, to create the object of the class, we must
//create a class that will inherit it. Also, when we use final keyword with a class, that means
//we cannot inherit the class.
//
//        2. for methods and variables(final, abstract, static): when we use final keyword with a method
//that means we cannot override the method. When we use abstract keyword with a method,
//that means we cannot define the body of the method, to define the body of that method,
//we need to create a subclass that will inherit that class where abstract method exist.
//When you use final keyword with a variable, that means that you cannot change the value
//of the variable, that is it has become a constant.
//when we use final keyword with a class, then that means we cannot inherit the class.
//OOP concepts: encapsulation, inheritance, abstraction and polymorphism

// Inheritance

// 5. types of inheritance (single level, multilevel,multiple, hierarchical and hybrid)

// note : the object of a subclass (child class) is also an object of a superclass (parent class).
class transportation{
    public void addMethod(int x, int y){
        System.out.println(x+y);
    }
    
    public void subMethod(int x, int y){
        System.out.println(x-y);
    }
}

// Modification(importance of inheritance)

// single level inheritance 

class Horse extends transportation{

    public void productMethod(int x, int y){
        System.out.println(x*y);
    }    
}


public class InheritanceDemo2 {

    public static void main(String[] args) {
         transportation t = new transportation();
        t.addMethod(46,544);

        Horse h = new Horse();

        h.addMethod(12,23);
    }
}
