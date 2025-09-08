package com.example.books;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    Long save(Book book);
    Optional<Book> findById(Long id);
    List<Book> findAll();
    boolean update(Long id, Book book);
    boolean deleteById(Long id);
    boolean existsById(Long id);
}
