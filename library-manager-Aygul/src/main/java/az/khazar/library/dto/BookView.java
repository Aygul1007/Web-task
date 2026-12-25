package az.khazar.library.dto;

/** A book for the HTML pages. The pages show all fields, so isbn and pages are here too. */
public record BookView(Long id, String title, String author, String isbn, int pages, boolean available) {
}
