package com.example.books;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book create(Book book) {
        Long id = repo.save(book);
        book.setId(id);
        return book;
    }

    public Book getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Book not found: " + id));
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book update(Long id, Book changes) {
        if (!repo.existsById(id)) throw new NotFoundException("Book not found: " + id);
        repo.update(id, changes);
        changes.setId(id);
        return changes;
    }

    public void delete(Long id) {
        if (!repo.deleteById(id)) throw new NotFoundException("Book not found: " + id);
    }
}
