import java.util.*;


class InvalidApplicationException extends RuntimeException{
    public InvalidApplicationException(String message){
        super(message);
    }
}

class LoanRejectionException extends Exception{
    public LoanRejectionException(String message){
        super(message);
    }

    public LoanRejectionException(String message, Throwable cause){
        super(message,cause);
    }
}

public class JAVA {

}
