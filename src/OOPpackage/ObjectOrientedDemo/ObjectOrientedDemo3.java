package OOPpackage.ObjectOrientedDemo;
// OOP  concepts : encapsulation , inheritance , polymorphism, and abstraction

class student{
    String studentsName;
    int studentAge;
    public student(String name,int age){
        this.studentsName = name;//s2.studentName = david;
        this.studentAge = age;
    }

    public void studentInfo(){
        System.out.println("You are welcome "+ this.studentsName+" you are "+this.studentAge+" years old");
    }
    public void info(){
        System.out.println("You are welcome "+ studentsName+" you are "+studentAge+" years old");
    }

    // static block : this is a block of code that will be executed immediately the class is being instantiated

    static {
        System.out.println("Hello static block");
    }
}


public class ObjectOrientedDemo3 {
    public static void main(String[] args) {
        student s1 = new student("David",23);
        student s2 = new student("Paul",26);
        student s3 = new student("Patrick",27);
//
//        s2.studentsName ="Paul";
//        s2.studentAge = 26;
//
//        s3.studentsName = "Patrick";
//        s3.studentAge = 27;
//
        s1.studentInfo();
        s2.studentInfo();
        s3.studentInfo();

//        s1.info();
//        s2.info();


        ObjectOrientedDemo4 obj = new ObjectOrientedDemo4();
//        ObjectOrientedDemo4 obj1 = new ObjectOrientedDemo4("John", 21);
//        ObjectOrientedDemo4 obj2 = new ObjectOrientedDemo4("paul", 25, 200);
//        ObjectOrientedDemo4 obj3 = new ObjectOrientedDemo4("Peter", 27, 300);


//        obj3.show1();
//        obj1.show();

    }
}
