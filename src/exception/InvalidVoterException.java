package exception;

public class InvalidVoterException extends RuntimeException{ //making it parent for running time exception
    public InvalidVoterException(String message){
        super(message);
    }
}
