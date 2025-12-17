package Com.personal.Be.Domain.exception;

public class InvalidTicketTypeException extends RuntimeException {
    public InvalidTicketTypeException(String message) {
        super(message);
    }
}
