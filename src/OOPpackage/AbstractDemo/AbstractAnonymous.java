package OOPpackage.AbstractDemo;

abstract  class SoftCode{
    int r;
    static int e = 32;

    public static int y = 32;

    public abstract void soft3();

    public void soft1(){
        System.out.println("Hello soft1 method");
    }

}

public class AbstractAnonymous {
    public static void main(String[] args) {
        SoftCode s = new SoftCode() {
            @Override
            public void soft3() {
                System.out.println("Hello soft3 method in anonymous class");
            }
            public void soft2(){
                System.out.println("Hello soft1 method in anonymous class");
            }
        };
        s.soft1();
        s.soft3();
    }
}
