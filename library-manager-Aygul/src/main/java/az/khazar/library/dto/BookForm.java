package az.khazar.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Data of the page "Add a book".
 * Spring creates an empty object and fills it with setters, so this is not a record.
 */
public class BookForm {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title is too long")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 200, message = "Author is too long")
    private String author;

    @NotNull(message = "ISBN must have 13 digits")
    @Pattern(regexp = "[0-9]{13}", message = "ISBN must have 13 digits")
    private String isbn;

    /** Integer can be null (an empty input), int cannot. */
    @NotNull(message = "A book must have at least 1 page")
    @Min(value = 1, message = "A book must have at least 1 page")
    private Integer pages;

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPages() {
        return pages;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }
}
