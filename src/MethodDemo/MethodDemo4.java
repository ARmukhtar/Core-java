package MethodDemo;

public class MethodDemo4 {
    // adding numbers
    public static int add1(int x,int y){
        return x + y;

    }
    public static int addNewMethod(double x, int y){
        return (int)(x+y);

    }
    public static double add2(int x, int y, int z){
        return x+y+z;

    }
    public static double add3(int x, int y, int z, int k){
        return x+y+z+k;

    }

    public static double allAdd(int...val) {
        double sum = 0;
        for (int x : val) {
            sum += x;
        }
        return sum;
    }

    public static void main(String[] args) {
//        System.out.println(MethodDemo4.add1(3,2));
//        System.out.println(MethodDemo4.add2(3,2,5));
//        System.out.println(MethodDemo4.add3(3,2,4,5));

        System.out.println(allAdd(11,22,33,44,55,66,77,88,99));


        // Reminder
        int[] nums = {4,5,6,7,8};

        double sum =0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        System.out.println(sum);


        for (int x : nums) {
            sum += x;
        }
        System.out.println(sum);
    }


    }


