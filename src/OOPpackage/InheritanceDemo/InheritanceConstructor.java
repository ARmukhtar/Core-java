package OOPpackage.InheritanceDemo;

class Demo1{

    public Demo1(){
        System.out.println("This is a non param constructor in Demo1 class");
    }

    public Demo1(int i){
        System.out.println("This is an int param constructor in Demo1 class");
    }

    public Demo1(int i,int j){
        System.out.println("This is a double param constructor in Demo1 class");
    }


}


class Demo2{

    public Demo2(){
        System.out.println("This is a non param constructor in Demo2 class");
    }

    public Demo2(int i){
//        super();
        System.out.println("This is an int param constructor in Demo2 class");
    }

    public Demo2(int i,int j){
//        super();
        System.out.println("This is a double param constructor in Demo2 class");
    }


}



public class InheritanceConstructor {
    public static void main(String[] args) {
//        Demo1 d1= new Demo1();
//        Demo1 d1 = new Demo1(44);

//        Demo2 d = new Demo2();
//        Demo2 d3 = new Demo2(7);

        Demo2 d2 = new Demo2(33,44);

//        Demo2 d3 = new Demo2(4);



    }
}
