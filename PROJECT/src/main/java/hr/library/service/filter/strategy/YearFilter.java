package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;
import java.util.stream.Collectors;

public class YearFilter implements BookFilterStrategy {
    private int year;
    public YearFilter(int year) {
        this.year = year;
    }

    @Override
    public List<Book> filter(List<Book> books) {
        return books.stream()
                .filter(book -> book.getPublicationYear() == year)
                .collect(Collectors.toList());
    }
}
