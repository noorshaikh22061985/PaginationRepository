package com.entelens.demo.dto;

//import java.awt.print.Book;
import java.time.LocalDate;

import com.entelens.demo.entity.Book;

public record BookDto(
        Long id,
        String title,
        String author,
        String isbn,
        LocalDate publishedDate
) {

    /**
     * Factory method to convert Entity → DTO
     */
    public static BookDto fromEntity(Book book) {
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublishedDate()
        );
    }
}
