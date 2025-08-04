package exceptions;

// exception for when an action is cancelled
public class CancelledActionException extends Exception {
    
    public CancelledActionException() {
    }

    public CancelledActionException(String msg) {
        super(msg);
    }
}
