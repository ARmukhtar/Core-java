package ExceptionDemo;

import java.util.Scanner;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        // Why finally block?
        // if you consider Exception class before other subclass , what will happen?
        // Note: Exception class is a generic exception that is , it is the superclass for all Exception

        int i,j,k;
        i = 50;
        j = 10;

        int ar[] = {4,5,6};

        try{
            k = i/j;
            System.out.println("The value of k is "+k);
            System.out.println(ar[4]);
            System.out.println("Good bye");
        }
//        catch (Exception e) {
//            System.out.println("Something went wrong");
//        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide by 0");
            System.out.println("Good bye");
        }

        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Out of range");
            System.out.println("Good bye");
        }
        catch (Exception e){
            System.out.println("Something went wrong");
        }


    }
}
