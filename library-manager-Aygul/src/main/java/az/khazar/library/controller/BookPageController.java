package az.khazar.library.controller;

import az.khazar.library.dto.BookForm;
import az.khazar.library.mapper.BookMapper;
import az.khazar.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Answers with HTML pages from the folder templates. */
@Controller
public class BookPageController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    public BookPageController(BookService bookService, BookMapper bookMapper) {
        this.bookService = bookService;
        this.bookMapper = bookMapper;
    }

    @GetMapping("/books")
    public String list(Model model) {
        model.addAttribute("pageTitle", "All books");
        model.addAttribute("books", bookService.findAllForPage());
        return "books";
    }

    @GetMapping("/books/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findByIdForPage(id));
        return "book-details";
    }

    @GetMapping("/books/new")
    public String emptyForm(Model model) {
        model.addAttribute("book", new BookForm());
        return "book-form";
    }

    @PostMapping("/books")
    public String save(@Valid @ModelAttribute("book") BookForm form,
                       BindingResult result,
                       RedirectAttributes ra) {

        // Annotations cannot look into the database, so this check is written by hand.
        if (bookService.isbnExists(form.getIsbn())) {
            result.rejectValue("isbn", "isbn.exists", "This ISBN is already in the library");
        }

        // Something is wrong: show the same form again with the messages.
        if (result.hasErrors()) {
            return "book-form";
        }

        bookService.create(bookMapper.toRequest(form));
        ra.addFlashAttribute("message", "The book was saved.");
        return "redirect:/books";
    }
}
