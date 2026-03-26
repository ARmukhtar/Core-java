package ExceptionDemo;

public class ExceptionDemo1 {
    public static void main(String[] args) {
        int i,j,k;

        i = 50;
        j = 0;

        int ar[] = {4,5,6};

        try{
            k = i/j;
            System.out.println("The value of k is "+k);
            System.out.println(ar[5]);
        }
        catch(ArithmeticException  | ArrayIndexOutOfBoundsException e1){
            System.out.println(e1.getMessage());
//            System.out.println(e1.getMessage());
        }
    }
}
