package MethodDemo;

public class MethodDemo6 {
    // Usefulness of Methods

    // if we are to write ajava code to sum all the values from a number to a particular number , then we should use a method

    public static int addNum (int x, int y){
        int my_sum = 0;

        for (int i=x; i<=y; i++){
            my_sum+=i;
        }
        return my_sum;
    }
    // If we are to write a java code to sum all the even numbers from a number to a particular number , then we should use a method

    public static int addEvennum(int x, int y){
        int my_sum =0;
        for(int i=x; i<=y; i++){
            if(i%2==0){
                my_sum+=i;

            }
        }
        return my_sum;
    }

//    if we are to write a java code to give the multiplication table of any number we should use a method

    public static void table(int x){
        for (int i =1; i <=12; i++){
            System.out.println(x+"x"+i+"="+x*i);
        }

    }

    // if we are to write a java code to give the sum of all the even numbers from an array of integer we should use a method

    public static int  addEvenNumArray(int[] nums){
        int my_sum =0;
        for(int j: nums){
            if (j%2==0){
                my_sum+=j;
            }
        }
        return my_sum;
    }

    public static void main(String[] args) {
//        System.out.println(addNum(10,30));
//        System.out.println(addEvennum(10,50));
        // table(120)

        int[] val = {3,4,8,21,5,7};
        int [] val1 ={13,14,2,1,3,20};

        System.out.println(addEvenNumArray(val1));




    }










}
