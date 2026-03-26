package ExceptionDemo;

public class ExceptionIntro {

    public static void main(String[] args) {
        // checked exception (example is BufferedReader)
        // Unchecked exception (example are ArithmeticException etc.)

        // Statements

        //1. Normal statement: Int x = 5;
        //2. Critical statement  // k = i/j

        int i,j,k;

        i = 50;
        j = 10;

        int nums[] ={ 10,5,6};

        System.out.println(i/j);
        System.out.println(nums[4]);


        try {
            System.out.println("Hello exception");
            k = i/j;

//            System.out.println("The value of k is "+k);
            System.out.println(nums[7]);
            System.out.println("Hello new exception");
        }

        catch (ArithmeticException e){
            System.out.println("Cannot divide by 0");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Out of range");
        }



    }
}
