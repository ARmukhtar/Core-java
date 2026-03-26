package Assignment;

import java.util.Scanner;

class Circle{
    double pie =3.14 ;
    double radius ;

    public Circle() {
        this.radius = 1;
    }

    public Circle(double radius) {

        this.radius = radius;
    }
    public double getArea(double radius){
        double area ;
        area = pie*(radius*radius);
        return area;
    }
    public double getPerimeter(double radius){
        double peri;
        peri = 2 * pie * radius;
        return peri;
    }
}

public class Exam2 {



    public static void main(String[] args) {
//        Question 3
//        3a
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter: ");
//        int number = 0 , max = 0;
//        number = input.nextInt();
//        max = number;
//        while(number != 0){
//            System.out.println("Enter: ");
//            number = input.nextInt();
//            if(number > max) {
//                max = number;
//            }
//        }
//        System.out.println(max);
//        System.out.println(number);
//
////        (iii) Declaration of a file path
////        (iv)
//        int [] array = {2,3,4,5,0};
//        int [] array1 = new int[5];

//        3b
//        (i) nextInt - it used to accept integer as an input
//        (ii) nextDouble - it used to accept double as an input
//        (iii) nextLine - it used to accept String as an input
//        (iv) nextFloat - it used to accept float as an input

//        3c
        // String is immuttable, that is unchangeable

        String name = "ridwan"; // (101) heap memory
        name = "alex"; //  (102)

        // Garbage collector
        // It is not changing from ridwan to alex, instead it is creating another object in the heap memory and as times goes on ,
        // the first object which is holding which is holding ridwan will be finished and be eligible for garbage collection.
//
//        Exam2 ob = new Exam2();
//       int add= ob.max(109, 23, 45);
//        System.out.println(add);
//        double sub= ob.max(10.9, 10.92, 4.5);
//        System.out.println(sub);

        Circle c = new Circle();

        System.out.println(c.getPerimeter(3));

    }
    public int max(int x, int y, int z){
        int num = x;

        if(y > num){
            num = y;
        }
        if(z>num){
            num = z;
        }
        return num;
    }
    public double max(double x, double y, double z){
        double num = x;

        if(y > num){
            num = y;
        }
        if(z>num){
            num = z;
        }
        return num;
    }
}
