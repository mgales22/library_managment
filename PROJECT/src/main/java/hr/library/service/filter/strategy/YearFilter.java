package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;
import java.util.stream.Collectors;
/**
 * Filter strategy for filtering books by year.
 */
public class YearFilter implements BookFilterStrategy {
    private int year;
    /**
     * Instantiates a new {@link YearFilter} object.
     *
     * @param year the year to filter by
     */
    public YearFilter(int year) {
        this.year = year;
    }

    /**
     * Filters the given list of books by year.
     *
     * @param books the list of books to filter
     * @return the filtered list of books
     */
    @Override
    public List<Book> filter(List<Book> books) {
        return books.stream()
                .filter(book -> book.getPublicationYear() == year)
                .collect(Collectors.toList());
    }
}
