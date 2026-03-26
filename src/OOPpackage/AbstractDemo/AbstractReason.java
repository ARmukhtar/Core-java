package OOPpackage.AbstractDemo;

class Reason{
    public void show(Number n){
        System.out.println("This is a number method");
    }

//    public void show(Integer n){
//        System.out.println("This is a integer method");
//    }

//    public void show(Double d){
//        System.out.println("This is a double method");
//    }

//    public void show(Float i){
//        System.out.println("This is a float method");
//    }
}

public class AbstractReason {
    public static void main(String[] args) {
        Reason r = new Reason();

        r.show(34);
    }

}
