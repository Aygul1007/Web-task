package az.khazar.library.service;

import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.BookView;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;
import az.khazar.library.exception.BookNotFoundException;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.mapper.BookMapper;
import az.khazar.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/** The rules of the library. Both controllers use this class. */
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    // ---------- used by the REST API ----------

    public BookResponse create(CreateBookRequest request) {
        if (isbnExists(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }

        Book newBook = bookMapper.toEntity(request);
        Book savedBook = bookRepository.save(newBook); // now the book has an id
        return bookMapper.toResponse(savedBook);
    }

    public List<BookResponse> findAll() {
        List<BookResponse> answer = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            answer.add(bookMapper.toResponse(book));
        }
        return answer;
    }

    public BookResponse findById(Long id) {
        Book book = loadBook(id);
        return bookMapper.toResponse(book);
    }

    // ---------- used by the HTML pages ----------

    public List<BookView> findAllForPage() {
        List<BookView> answer = new ArrayList<>();
        for (Book book : bookRepository.findAll()) {
            answer.add(bookMapper.toView(book));
        }
        return answer;
    }

    public BookView findByIdForPage(Long id) {
        Book book = loadBook(id);
        return bookMapper.toView(book);
    }

    public boolean isbnExists(String isbn) {
        return bookRepository.existsByIsbn(isbn);
    }

    // ---------- helper ----------

    private Book loadBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}
