package az.khazar.library;

import az.khazar.library.entity.Book;
import az.khazar.library.repository.BookRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** MockMvc sends requests without a browser. Transactional cleans the database after each test. */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class LibraryApplicationTests {

    private static final String ISBN = "9780143035008";

    @Autowired
    MockMvc mockMvc;

    @Autowired
    BookRepository bookRepository;

    // ---------- REST API ----------

    @Test
    @DisplayName("POST /api/books saves a correct book")
    void apiSavesBook() throws Exception {
        String json = """
                {"title": "Anna Karenina", "author": "Leo Tolstoy", "isbn": "9780143035008", "pages": 864}
                """;

        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.available").value(true))
                .andExpect(jsonPath("$.isbn").doesNotExist());

        mockMvc.perform(get("/api/books"))
                .andExpect(jsonPath("$[0].title").value("Anna Karenina"));

        // the same book again
        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("ISBN is already in the library: " + ISBN));
    }

    @Test
    @DisplayName("POST /api/books with bad data returns 400 and four messages")
    void apiRejectsBadBook() throws Exception {
        String json = """
                {"title": "", "author": "", "isbn": "123", "pages": 0}
                """;

        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Check your data"))
                .andExpect(jsonPath("$.fieldErrors.title").value("Title is required"))
                .andExpect(jsonPath("$.fieldErrors.author").value("Author is required"))
                .andExpect(jsonPath("$.fieldErrors.isbn").value("ISBN must have 13 digits"))
                .andExpect(jsonPath("$.fieldErrors.pages").value("A book must have at least 1 page"));

        assertThat(bookRepository.count()).isZero();
    }

    @Test
    @DisplayName("POST /api/books with {} returns 400, not 500")
    void apiRejectsEmptyJson() throws Exception {
        mockMvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.length()").value(4));
    }

    @Test
    @DisplayName("GET /api/books/999 returns 404")
    void apiBookNotFound() throws Exception {
        mockMvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Book not found: 999"));
    }

    // ---------- pages ----------

    @Test
    @DisplayName("The list page without books")
    void emptyList() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(content().string(containsString("There are no books yet")))
                .andExpect(content().string(containsString("Khazar Library")));
    }

    @Test
    @DisplayName("The list page shows Long read only for more than 500 pages")
    void longReadLabel() throws Exception {
        bookRepository.save(new Book("Exactly 500", "Author", "1000000000001", 500, true));
        mockMvc.perform(get("/books")).andExpect(content().string(not(containsString("Long read"))));

        bookRepository.save(new Book("More than 500", "Author", "1000000000002", 501, true));
        mockMvc.perform(get("/books")).andExpect(content().string(containsString("Long read")));
    }

    @Test
    @DisplayName("The details page shows every field")
    void detailsPage() throws Exception {
        Book book = bookRepository.save(new Book("Anna Karenina", "Leo Tolstoy", ISBN, 864, false));

        mockMvc.perform(get("/books/" + book.getId()))
                .andExpect(content().string(containsString("Leo Tolstoy")))
                .andExpect(content().string(containsString(ISBN)))
                .andExpect(content().string(containsString("864")))
                .andExpect(content().string(containsString("Borrowed")));
    }

    // ---------- form ----------

    @Test
    @DisplayName("An empty form shows one message for each field")
    void emptyForm() throws Exception {
        mockMvc.perform(post("/books").param("title", "").param("author", "").param("isbn", "").param("pages", ""))
                .andExpect(view().name("book-form"))
                .andExpect(model().errorCount(4));
    }

    @Test
    @DisplayName("A too big number of pages shows a message, not an error page")
    void hugeNumberOfPages() throws Exception {
        mockMvc.perform(post("/books").param("title", "A").param("author", "B").param("isbn", ISBN)
                        .param("pages", "99999999999"))
                .andExpect(view().name("book-form"))
                .andExpect(content().string(containsString("Write a normal number of pages")));
    }

    @Test
    @DisplayName("A correct form saves the book; the second time the ISBN is refused")
    void saveForm() throws Exception {
        mockMvc.perform(post("/books").param("title", "Anna Karenina").param("author", "Leo Tolstoy")
                        .param("isbn", ISBN).param("pages", "864"))
                .andExpect(redirectedUrl("/books"))
                .andExpect(flash().attribute("message", "The book was saved."));

        mockMvc.perform(post("/books").param("title", "Copy").param("author", "Somebody")
                        .param("isbn", ISBN).param("pages", "10"))
                .andExpect(view().name("book-form"))
                .andExpect(content().string(containsString("This ISBN is already in the library")));

        assertThat(bookRepository.count()).isEqualTo(1);
    }
}
