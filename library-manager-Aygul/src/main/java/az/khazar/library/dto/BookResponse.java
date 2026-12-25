package az.khazar.library.dto;

/** JSON that goes back to the user. There is no isbn here on purpose. */
public record BookResponse(Long id, String title, String author, boolean available) {
}
