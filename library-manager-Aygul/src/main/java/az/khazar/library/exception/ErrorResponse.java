package az.khazar.library.exception;

import java.util.Map;

/** The JSON of every error. If the problem is not in the fields, fieldErrors is empty. */
public record ErrorResponse(int status, String message, Map<String, String> fieldErrors) {

    public ErrorResponse(int status, String message) {
        this(status, message, Map.of());
    }
}
