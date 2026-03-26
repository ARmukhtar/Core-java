package Assignment;

import java.util.Objects;

import static java.lang.Math.sqrt;

public class MethodSamples {
//    the product of odd number in @ dimension array
    public static int productOfOdd(int[][]nums){
        int product =1;
        for(int [] j: nums){
            for (int i:j){
                if (i%2==1){
                    product*=i;
            }

            }
        }
        return product;

    }

    public static int facOfNum(int x){
        int fac =1;
        if(x>0){
            fac = x * facOfNum(x-1);
            return fac;
        }
        else{
            return fac;
        }
    }

    public static double sqOfEven(double [] sqRoot){
        double sq =0;
        for (double j : sqRoot){
            if(j%2==0){
                sq+=sqrt(j) ;

            }
        }
        return sq;
    }

    public static void vowel(String vow){
        char[] vowel= {'a','A','e','E','i','I','o','O','u','U'};
        int count = 0;
        char [] chars = vow.toCharArray();
for (char i:chars) {
    for (char j : vowel) {
        if (j == i) {
            count++;
        }


    }
}
    if(count==1){
        System.out.println("The vowel in the word is 1");
    }
    else {
        System.out.println("The vowels in the word is "+count);
    }


    }

    public static String vowel1(String word){
        char[]chars= {'a','A','e','E','i','I','o','O','u','U'};
        int sum=0;
        for (int i=0; i<word.length();i++){
            for(char j : chars){
                if(word.charAt(i)==j){
                    sum+=1;
                }
            }
        }
        if(sum<2){
            return "We have "+sum+" vowel letter in"+word;
        }
        else{
            return "We have "+sum+" vowel letters in "+word;
        }
    }


    public static void main(String[] args) {
//        int[][]arr={{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,17,18,19,20}};
//        System.out.println(MethodSamples.productOfOdd(arr));
//        System.out.println(MethodSamples.facOfNum(5));
//        double [] arr1 = {1,2,3,4,5,6,7,8,9,10};
//        System.out.println(MethodSamples.sqOfEven(arr1));
        System.out.println(MethodSamples.vowel1("Ramadan adebisi"));
    }

}
