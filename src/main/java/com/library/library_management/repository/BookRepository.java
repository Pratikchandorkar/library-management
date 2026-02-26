package com.library.library_management.repository;

import com.library.library_management.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    // For boolean fields, use: findByPropertyFalse() or findByPropertyTrue()
    List<Book> findByIssuedFalse();
    List<Book> findByIssuedTrue();
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);
    List<Book> findByIssued(boolean issued);
}