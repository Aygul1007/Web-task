package az.khazar.library.mapper;

import az.khazar.library.dto.BookForm;
import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.BookView;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;
import org.springframework.stereotype.Component;

/** Copies data from one type of object to another. There is no other logic here. */
@Component
public class BookMapper {

    /** JSON -> database. The last argument is available: a new book is always in the library. */
    public Book toEntity(CreateBookRequest request) {
        return new Book(request.title(), request.author(), request.isbn(), request.pages(), true);
    }

    /** Database -> JSON. */
    public BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.isAvailable());
    }

    /** Database -> HTML page. */
    public BookView toView(Book book) {
        return new BookView(book.getId(), book.getTitle(), book.getAuthor(),
                book.getIsbn(), book.getPages(), book.isAvailable());
    }

    /** HTML form -> the same request that the REST API uses. */
    public CreateBookRequest toRequest(BookForm form) {
        return new CreateBookRequest(form.getTitle(), form.getAuthor(), form.getIsbn(), form.getPages());
    }
}
