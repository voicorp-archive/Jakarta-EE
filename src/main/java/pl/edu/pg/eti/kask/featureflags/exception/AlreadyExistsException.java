package pl.edu.pg.eti.kask.featureflags.exception;

/**
 * The resource cannot be created because it already exists. Controllers translate it to HTTP 409.
 */
public class AlreadyExistsException extends RuntimeException {

    public AlreadyExistsException(String message) {
        super(message);
    }

}
