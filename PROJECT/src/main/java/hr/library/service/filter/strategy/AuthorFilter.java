package hr.library.service.filter.strategy;

import hr.library.model.Book;

import java.util.List;
import java.util.stream.Collectors;

public class AuthorFilter implements BookFilterStrategy {
    private String author;
    public AuthorFilter(String author) {
        this.author = author.toLowerCase();
    }
    @Override
    public List<Book> filter(List<Book> books) {
        return books.stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(author))
                .collect(Collectors.toList());
    }
}
