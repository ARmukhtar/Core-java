package OOPpackage.InnerClassDemo;

// Inner class: there are 3 types of inner class

// 1. Member class
// 2. Static class
// 3. Anonymous class


class Erudite1{
    int x =10;
    public void my_outer(){
        System.out.println("This is an outer method");
    }

    class inner{ // member class
        int y = 15;

        public void my_inner(){
            System.out.println("This is an inner method ");
        }
    }

    static class inner1{ // static class
        int m = 25;

        public void my_inner1(){
            System.out.println("Thsi is an inner1 method in astatic class");
        }

    }
}
public class InnerClassIntro {
    public static void main(String[] args) {
        Erudite1 myOuterObj = new Erudite1();

        myOuterObj.my_outer();

        System.out.println(myOuterObj.x);
//        note : we cannot create the object of inner class directly

//        Inner myInner = new Inner();

        Erudite1.inner myInner = myOuterObj.new inner();
        myInner.my_inner();

        Erudite1.inner1 myInner1 = new Erudite1.inner1();
        // myInner.my_inner();

        myInner1.my_inner1();
    }
}
