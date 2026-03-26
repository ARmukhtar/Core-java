package ExceptionDemo;

public class AptechException extends Exception {
    public AptechException(){

    }

    public AptechException(String str) {
        super(str);
    }
}
