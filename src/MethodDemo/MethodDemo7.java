package MethodDemo;

public class MethodDemo7 {
    // Recursion (This is when a method is calling itself)

    public static int sumOfNum(int x){
        int sum =0;
        if(x>0){
            sum = x + sumOfNum(x-1); // sum = 5+
            return sum;
        }
        else{
            return sum;
        }



        }


public static int power(int x, int y){
        int result =1;

        if(y>0){
            result=x*power(x, y-1);
        }
    return result;
}

    public static void main(String[] args) {
//        sumOfNum(5) = 5 + sumOfNum(4)
//        sumOfNum(4) = 4 + sum0fNum(3)
//        sumOfNum(3) = 3 + sum0fNum(2)
//        sum0fNum(2) = 2 + sum0fNum(1)
//        sumOfNum(1) = 1 + sumOfNum(0) = 1 + 0
//
//        sum0fNum(5) = 5 + 4 + 3 + 2 + 1 + 0
//        sumOfNum(4) = 4 + 3 + 2 + 1 + 0
//        sum0fNum(3) = 3 + 2 + 1 + 0
//        sumOfNum(2) = 2 + 1 + 0

//        power(3,4)=3 * power(3,3)
//        power(3,3)=3 * power(3,2)
//        power(3,2)=3 * power(3,1)
//        power(3,1)=3 * power(3,0)= 3*1


//        power(3,4)= 3 * 3 * 3 * 3 * 1
//        power(3,3)= 3 * 3 * 3 * 1
//        power(3,2)= 3 * 3 * 1
//        power(3,1)= 3 * power(3,0)= 3 * 1












    }
}
