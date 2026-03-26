package OOPpackage.InterfacePackage;

// 1.Normal interface : this is the type that has than one abstract method
// 2. Single abstract method(sam) or functional interface: this is the type that has only one abstract method
// 3. Marker interface : this is the type that has no abstract method. (example is serializable)


class Status{
    public void showStat(){
        System.out.println("In status class method");
    }
}

interface MyWriter{
    int c = 6;
    void show();
    void show1();
}
@FunctionalInterface
interface MyWriterNew{
    void NewShow();
    // void show();
}
interface MyWriterNew1{
    void NewShow();
    // void show();
}

class Tesla implements MyWriter{

    @Override
    public void show() {
        System.out.println();
    }

    @Override
    public void show1() {
        System.out.println();

    }
}

class Mypen extends Status implements MyWriter{
    public void show(){
        System.out.println("This is a pen");
    }
    public void show1(){

    }
}
class MyPencil implements MyWriter,MyWriterNew,MyWriterNew1{

    @Override
    public void show() {

    }

    @Override
    public void show1() {

    }

    @Override
    public void NewShow() {

    }
}

interface NewInterface extends MyWriter{

}

class MyKit{
    public void display(MyWriter w){
        w.show();

    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
//        MyWriter mw = new MyWriter() ;
        MyKit k = new MyKit();

        MyWriter mpen = new Mypen();
        Status mpen1 = new Mypen();
//        Mypen mpen = new Mypen();

        MyPencil mp = new MyPencil();
        k.display(mp);

        mpen.show();


    }
}
