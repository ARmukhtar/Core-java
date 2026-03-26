package Assignment;

class apple{
    public void appleMethod(){
        System.out.println("This is the apple method in apple class");
    }
}

class orange extends apple{
    public void orangeMethod(){
        System.out.println("This is the orange method in orange class");
    }
}

class banana extends orange{
    public void bananaMethod(){
        System.out.println("This is the banana method in banana class");
    }
}

class pawpaw extends orange{
    public void pawpawMethod(){
        System.out.println("This is the pawpaw method in pawpaw class");
    }
}

class berry extends apple{
    public void berryMethod(){
        System.out.println("This is the berry method in berry class");
    }
}

public class InheritanceSample {
    public static void main(String[] args) {
        apple a = new apple();
        orange o =new orange();
        banana b = new banana();
        pawpaw p = new pawpaw();
        berry be = new berry();


    }

}
