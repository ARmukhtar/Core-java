package OOPpackage.InnerClassDemo;

class Test1{
    public void show(){
        System.out.println("This is a show method in test1 class");

    }
    public void show1(){
        System.out.println("This is a show1 method in test1 class");

    }
}

class Test2 extends  Test1{
    public void show(){
        System.out.println("This is method in test2 class");
    }
}



public class AnonymousDemo {
    public static void main(String[] args) {
//        Test2 t = new Test2();
//        Test1 t = new Test1();
//        t.show();

//        Test1 t = new Test1() {
//            public void show() {
//                System.out.println("This is a show method in Anonymous class");
//            }
//        };

//        t.show();

//        Test2 t = new Test2() {
//            public void show() {
//                System.out.println("This is a show method in Anonymous class");
//            }
//        };

//        t.show();

//        If there is a method in anonymous class but not in the original class, then we will not be able to call that method

//        Test1 t = new Test1() {
//            public void show() {
//                System.out.println("This is a show method in Anonymous class");
//            }

//        public void show1() {
//                System.out.println("This is a show1 method in Anonymous class");
//            }

//        public void show2() {
//                System.out.println("This is a show2 method in Anonymous class");
//            }

//        };

//        t.show();
//        t.show1();
//        t.show2();


//                Test1 t = new Test1() {
//            public void show() {
//                System.out.println("This is a show method in second Anonymous class");
//            }
//        };



// in summary , when the only purpose of a class is ust to override a method from another class then anonymous class is the best option to use
















    }
}
