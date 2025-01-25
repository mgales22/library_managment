package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;
import java.util.stream.Collectors;
/**
 * Filter strategy for filtering books by author.
 */
public class AuthorFilter implements BookFilterStrategy {
    private String author;
    /**
     * Instantiates a new {@link AuthorFilter} object.
     *
     * @param author the author to filter by
     */
    public AuthorFilter(String author) {
        this.author = author.toLowerCase();
    }
    /**
     * Filters the given list of books by author.
     *
     * @param books the list of books to filter
     * @return the filtered list of books
     */
    @Override
    public List<Book> filter(List<Book> books) {
        return books.stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author))
                .collect(Collectors.toList());
    }
}
