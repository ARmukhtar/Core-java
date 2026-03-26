package ExceptionDemo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExceptionDemo4 {
    // Intro to throws keyword to suppress exception.
    //Note: We always use throws keyword with a method.

    public static void main(String[] args) throws IOException, ArithmeticException,Exception {


        int i, j, k;

        i = 50;
        j = 0;



//        InputStreamReader inp = new InputStreamReader(System.in);

//        BufferedReader br = new BufferedReader(inp);

          BufferedReader br = new BufferedReader(  new InputStreamReader(System.in));

        int ar[] = {4,5,6};

    /*    System.out.println("Enter i: ");
        i = Integer.parseInt(br.readLine());
//        System.out.println("Enter j : 50");
//        int j = Interger.parseInt(br.readLine());

        k = i/j;
        System.out.println("value of i is"+i);
        */
        try{
            i = Integer.parseInt(br.readLine());
//        System.out.println("Enter j : 50");
//        int j = Interger.parseInt(br.readLine());

            k = i/j;
            System.out.println("value of i is"+i);
        } catch (Exception e) {
            System.out.println("No this is not expected data type");
        }
    }
}
