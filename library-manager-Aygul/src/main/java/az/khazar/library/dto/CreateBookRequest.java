package az.khazar.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * JSON that comes to POST /api/books.
 * Pattern and Min do not check null, that is why NotNull stands next to them.
 */
public record CreateBookRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title is too long")
        String title,

        @NotBlank(message = "Author is required")
        @Size(max = 200, message = "Author is too long")
        String author,

        @NotNull(message = "ISBN must have 13 digits")
        @Pattern(regexp = "[0-9]{13}", message = "ISBN must have 13 digits")
        String isbn,

        @NotNull(message = "A book must have at least 1 page")
        @Min(value = 1, message = "A book must have at least 1 page")
        Integer pages
) {
}
