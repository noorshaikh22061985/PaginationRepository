package com.entelens.demo.service;

//import java.awt.print.Book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.entelens.demo.dto.BookDto;
import com.entelens.demo.entity.Book;
import com.entelens.demo.repository.BookRepository;

@Service
@Transactional(readOnly = true)
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Fetch paginated books for UI (Vue magical scroller)
     *
     * @param pageable Spring pageable object
     * @return paginated BookDto page
     */
    public Page<BookDto> getBooks(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(this::toDto);
    }

    /**
     * Fetch single book by id
     */
    public BookDto getBookById(Long id) {
        return bookRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() ->
                        new IllegalArgumentException("Book not found with id: " + id)
                );
    }

    // -------------------------------
    // Mapper (Entity → DTO)
    // -------------------------------
    private BookDto toDto(Book book) {
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublishedDate()
        );
    }
}
