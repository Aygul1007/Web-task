package az.khazar.library.repository;

import az.khazar.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    /** Spring Data reads the method name and writes the query itself. */
    boolean existsByIsbn(String isbn);
}
