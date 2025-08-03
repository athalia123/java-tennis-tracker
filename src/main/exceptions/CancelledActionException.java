package exceptions;

public class CancelledActionException extends Exception {
    
    public CancelledActionException() {
    }

    public CancelledActionException(String msg) {
        super(msg);
    }
}
