package pl.edu.pg.eti.kask.featureflags.exception;

/**
 * The requested resource does not exist. Controllers translate it to HTTP 404.
 */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }

}
