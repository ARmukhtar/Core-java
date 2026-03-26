package OOPpackage;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigNumbers {
    public static void main(String[] args) {
        // long num = 456622273838383734893849y83873473477L
//
//        BigInteger num1 = new BigInteger("45");
//        BigInteger num2 = new BigInteger("45333333333333333333333334444444444444444444444444444444444446666666666666666667777777777777777755555555558888883");
//        BigInteger num3 = new BigInteger("10");
//        BigDecimal num4 = new BigDecimal("23.7");

//        System.out.println(num2);

//        System.out.println(num1 + num3);

//        System.out.println(num1.add(num3));
//        System.out.println(num1.subtract(num3));

        // Reminder
//
//        int m = 5;
//        int p = 4;
//
//        if(m>p){
//            System.out.println("Hello");
//        }
//        else{
//            System.out.println("Hiiii");
//        }

        // This cannot work  for BigInteger and BigDecimal

//        if(num1>num3){
//            System.out.println("Hello");
//        }
//
//        else{
//            System.out.println("hiiii");
//        }


        BigInteger num1 = new BigInteger("25");
        BigInteger num2 = new BigInteger("35");

        int x = num1.compareTo(num2);

        if(x == 1){
            System.out.println("num1 is greater num2");
        } else if (x == -1) {
            System.out.println("num2 is greater num1");
        }
        else{
            System.out.println("num1 is equal to num2");
        }




    }
}
