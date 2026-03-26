package Assignment;

import java.util.Scanner;

public class Assignment {
    public static int ARM(){
        int num = 5000 * 10000;
                return num;
    }
    int Ramadan(){
        int num = 5000 * 1000;
        return num;
    }
    public static void main(String[] args) {

        System.out.println(Assignment.ARM());
        Assignment rama = new Assignment();
        System.out.println(rama.Ramadan());
//        Scanner info = new Scanner(System.in);
//        System.out.print("enter the value of x:");
//
//        double x= info.nextDouble();
//
//        System.out.print("enter the value of y:");
//
//        double y = info.nextDouble();
//
//        System.out.print("enter the value of z:");
//
//        double z = info.nextDouble();
//
//        double numerator = Math.sqrt(x + Math.pow(y,2) + Math.pow(z,3));
//
//        double denum = 2*(Math.pow(x,3)) + Math.pow(y,1.0/3) + z;
//
//        double res = Math.pow(numerator/denum,1.0/4);
//        System.out.println("the value of the r is " + res);

//        Exercise 1 – Submission:
//        Write a program that calculates the ticket price of some public transport based on the age and,
//        conditionally, the salary of the users. Your program should behave as follows:
//• Read the age as integer value (you can assume correct user input)
//• If the age is negative, print the error message Invalid age
//• If the age is 7 or below, print Child ticket: 10$
//• If the age is between 8 and 17 (inclusive), print Teenager ticket: 15$
//• If the age is 18 or more, the ticket price depends on the salary:
//– Read the salary as integer value (you can assume correct user input)
//– If the salary is negative, print the error message Invalid salary
//– If the salary is 1000 or below, print Reduced adult ticket 1: 20$
//– If the salary between 1001 and 2000 (inclusive), print Reduced adult ticket 2: 25$
//– In all other cases, print Adult ticket: 30$

      /*  Scanner Exe = new Scanner(System.in);
        System.out.print("Enter your age: ");
        double age = Exe.nextInt();
        if (age<0){
            System.out.println("the error message Invalid age");
        }
       else if (age<=7){
            System.out.println("Child ticket: 10$");
        }
        else if (age>=8 && age<=17) {
            System.out.println("Teenager ticket: 15$");
        }
        else{
            System.out.print("Enter salary$: ");
            double salary = Exe.nextInt();
            if (salary < 0){
                System.out.println("the error message Invalid salary");
            }
            else if (salary <= 1000) {
                System.out.println("Reduced adult ticket 1: 20$");

            }
            else if(salary >= 1001 && salary<=2000){
                System.out.println("Reduced adult ticket 2: 25$");
            }
            else {
                System.out.println("Adult ticket: 30$");
            }
        }*/

//        Collect an integer from the user, if the value is divisible by 3 only, print the number is a multiple of 3 only,
//        if the value is divisible by 5 only, print teh number is a multiple of 5 only,
//        if the value is divisible by both 3 and 5 print the number is a multiple of 3 and 5
//        Scanner Exe = new Scanner(System.in);
//        System.out.print("Enter any number: ");
//        double num = Exe.nextInt();
//
//            if (num%5==0 && num%3==0) {
//                System.out.println("The number is a multiple of 3 and 5");
//        }
//        else if (num%5==0) {
//            System.out.println("The number is a multiple of 5 only");
//
//        }
//        else if(num%3==0){
//            System.out.println("The number is a multiple of 3 only");
//
//        }
//        else {
//            System.out.println("The number is not a multiple of 3 and 5");
//        }

//        for(int num = 1; num<=20; num++){
//            if (num%5==0 && num%3==0) {
//                System.out.println(num+" The number is a multiple of 3 and 5");
//            }
//            else if (num%5==0) {
//                System.out.println(num+" The number is a multiple of 5 only");
//
//            }
//            else if(num%3==0){
//                System.out.println(num+" The number is a multiple of 3 only");
//
//            }
//            else {
//                System.out.println(num+" The number is not a multiple of 3 and 5");
//            }
//
//        }
//        Scanner Exe = new Scanner(System.in);
//        System.out.print("Enter any number: ");
//        int n = Exe.nextInt();
//        int sum=0;
//        for(int j=1;j<=n; j++ ){
//            if(j%2==0){
//                sum+=j;
//
//            }
//
//        }
//        System.out.print("The sum of all the even between 1 and "+n+" is " +sum);

        // write a code to give the sum of all the numbers that are dividable by 3 and 5 from 1 to
        // the number collected from the user

//        Scanner Exe = new Scanner(System.in);
//    System.out.print("the Multiple of ");
//        int n = Exe.nextInt();
//        int product=1;
//      for(int j=1;j<=12; j++ ){
//          product=j*n;
//          System.out.println(n+"x"+j+"="+product);
//      }
//        Scanner Exe = new Scanner(System.in);
//    System.out.print("Enter any number: ");
//        int n = Exe.nextInt();
//        int x=0;
//        for(int i=2;i<n;i++){
//            int c= 0;
//
//
//            for(int j=1;j<i+1;j++){
//                if(i%j==0){
//                    c+=1;
//                }
//            }
//
//            if(c==2){
//                x+=i;
//
//            }
//
//        }   System.out.println("The sum of the prime number from 1 to "+n+" is "+x);
//        Scanner Exe = new Scanner(System.in);
//        System.out.print("Enter the number of subject: ");
//        int sub = Exe.nextInt();
//        double total=0;
//        double avg = 0;
//        for(int j=1;j<=sub;j++){
//            System.out.print("Enter the score for subject "+j+": ");
//        double score= Exe.nexDouble();
//        total+=score;
//        }
//        avg=total/sub;
//        System.out.print("Your average score is : "+avg);


//        Scanner Exe = new Scanner(System.in);
//        System.out.print("Enter the number of subject: ");
//        int sub = Exe.nextInt();
//        int total=0;
//        double avg = 0.0;
//
//        int j =1;
//        while (j<=sub){
//            System.out.print("Enter the score for subject "+j+": ");
//            double score= Exe.nextDouble();
//            total+=score;
//            j++;
//        }
//        avg=total/sub;
//        System.out.print("Your average score is : "+avg);




    }
}
