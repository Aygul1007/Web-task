package az.khazar.library.exception;

/** There is no book with this id (status 404). */
public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(Long id) {
        super("Book not found: " + id);
    }
}
