package OOPpackage.InheritanceDemo;

// We cannot inherit more than one class in java because of code ambiguity
// that means to achieve multiple inheritance in java , we need an interface


class inverter1{
    public void show(){
        System.out.println("Hello inverter1");
    }
}

class inverter2{
    public void show(){
        System.out.println("Hello inverter 2");
    }
}

class inverter3 extends inverter1{
    public void show(){
        // super.show
        System.out.println("Hello inverter 3");
    }
}

public class MultipleInheritanceNotAllowed {

    public static void main(String[] args) {
        // inverter1 ob1 = new inverter1();
        inverter3 ivt = new inverter3();
        ivt.show();
    }
}
