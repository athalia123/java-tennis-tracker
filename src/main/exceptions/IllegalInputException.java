package exceptions;

// exception for when an input is not accepted
public class IllegalInputException extends Exception {
    
    public IllegalInputException() {
    }

    public IllegalInputException(String msg) {
        super(msg);
    }
}
