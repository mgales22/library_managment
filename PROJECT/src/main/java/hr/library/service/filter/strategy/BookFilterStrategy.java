package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;
/**
 * Filter strategy for filtering books.
 */
public interface BookFilterStrategy {
    List<Book> filter(List<Book> books);
}