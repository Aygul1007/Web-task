package az.khazar.library.exception;

/** The library already has a book with this ISBN (status 409). */
public class DuplicateIsbnException extends RuntimeException {

    public DuplicateIsbnException(String isbn) {
        super("ISBN is already in the library: " + isbn);
    }
}
