package OOPpackage.AbstractDemo;

abstract class Writer{
    public abstract void show();
}


class Pen extends Writer{
    public void show(){
        System.out.println("This is a pen");
    }
}

class Pencil extends Writer{
    public void show(){
        System.out.println("This is a pencil ");
    }
}

class Marker extends Writer{
    public void show(){
        System.out.println("This is a Marker ");
    }
}

class Kit{
    public void display(Writer p){
        p.show();
    }

    public void display(Pen p){
        p.show();
    }

    public void display(Pencil p){
        p.show();
    }
    public void display(Marker p){
        p.show();
    }
}


public class AbstractExample {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Pencil pencil = new Pencil();
        Marker marker = new Marker();

        Kit k = new Kit();

        k.display(pen);
        k.display(marker);
        k.display(pencil);


    }

}
