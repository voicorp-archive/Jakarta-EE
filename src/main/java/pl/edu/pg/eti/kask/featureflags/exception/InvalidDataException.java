package pl.edu.pg.eti.kask.featureflags.exception;

/**
 * The client sent data the business logic cannot accept. Controllers translate it to HTTP 400.
 */
public class InvalidDataException extends RuntimeException {

    public InvalidDataException(String message) {
        super(message);
    }

}
