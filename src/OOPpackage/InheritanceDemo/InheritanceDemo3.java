package OOPpackage.InheritanceDemo;


// Multilevel inheritance

class vehicle{
    public void vehicleMethod(){
        System.out.println("Hello method1 in vehicle class");
    }
}

class car extends vehicle{
    public void carMethod(){
        System.out.println("Hello car method in car class");
    }
}

class bus extends car{
    public void busMethod(){
        System.out.println("Hello Bus method in bus class");
    }
}

public class InheritanceDemo3 {
    public static void main(String[] args) {
        vehicle v =new vehicle();
        v.vehicleMethod();

        car c = new car();
        c.carMethod();
        c.vehicleMethod();

        bus b = new  bus();
        b.busMethod();
        b.carMethod();
        b.vehicleMethod();

    }
}
