package az.khazar.library.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Catches the exceptions of all controllers and turns them into JSON.
 * ResponseStatus sets the HTTP status, the returned object becomes the body.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse badData(MethodArgumentNotValidException exception) {
        Map<String, String> fieldErrors = new LinkedHashMap<>();
        exception.getFieldErrors()
                .forEach(error -> fieldErrors.put(error.getField(), error.getDefaultMessage()));
        return new ErrorResponse(400, "Check your data", fieldErrors);
    }

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse bookNotFound(BookNotFoundException exception) {
        return new ErrorResponse(404, exception.getMessage());
    }

    @ExceptionHandler(DuplicateIsbnException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse duplicateIsbn(DuplicateIsbnException exception) {
        return new ErrorResponse(409, exception.getMessage());
    }

    /** A wrong address, for example /abc. Without this method it would be a 500. */
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse wrongAddress(NoResourceFoundException exception) {
        return new ErrorResponse(404, "This address does not exist");
    }

    /** All other errors. The programmer reads the log, the user gets only a general message. */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse otherError(Exception exception) {
        logger.error("Unexpected error", exception);
        return new ErrorResponse(500, "Something went wrong");
    }
}
