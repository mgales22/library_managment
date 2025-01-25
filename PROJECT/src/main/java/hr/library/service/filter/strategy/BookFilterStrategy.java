package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;

public interface BookFilterStrategy {
    List<Book> filter(List<Book> books);
}