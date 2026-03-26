package OOPpackage.InheritanceDemo;
// hierarchical inheritance ( parent class has more than one child class)

class vehicle1{
    public void vehicleMethod1(){
        System.out.println("hello method1 in vehicle1 class");
    }
}

class car1 extends vehicle1{
    public void car1Method(){
        System.out.println("hello car method in car1 class");
    }
}

class bus1 extends vehicle1{
    public void bus1Method(){
        System.out.println("hello bus1 method in bus1 class");
    }
}

class trailer extends vehicle1{
    public void trailerMethod(){
        System.out.println("hello trailer method in trailer class");
    }
}



public class InheritanceDemo4 {

    public static void main(String[] args) {
        car1 c = new  car1();
        bus1 b = new bus1();
        trailer t = new trailer();

    }
}
