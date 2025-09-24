package com.shamik.bookmanager.services;

import java.time.LocalDate;
import java.util.List;

import com.shamik.bookmanager.models.Book;
import com.shamik.bookmanager.models.BorrowingRecord;
import com.shamik.bookmanager.models.Patron;
import com.shamik.bookmanager.repositories.BookRepository;
import com.shamik.bookmanager.repositories.BorrowingRecordRepository;
import com.shamik.bookmanager.repositories.PatronRepository;

public class BorrowingRecordService {
    
    private final BorrowingRecordRepository borrowingRecordRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;

    public BorrowingRecordService(BorrowingRecordRepository borrowingRecordRepository,
                                BookRepository bookRepository,
                                PatronRepository patronRepository) {
        this.borrowingRecordRepository = borrowingRecordRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }

    public BorrowingRecord borrowBook(Long bookId, Long patronId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        Patron patron = patronRepository.findById(patronId).orElse(null);
        
        // Cheeck if book is available for borrowing
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book is not available for borrowing");
        }

        // Check if patron is eligible to borrow a book
        if (patron.getBorrowedBooks().size() >= patron.getMaxBorrowLimit()) {
            throw new IllegalStateException("Patron has reached the maximum allowed borrowed books");
        }

        BorrowingRecord record = new BorrowingRecord();
        record.setBook(book);
        record.setPatron(patron);
        record.setBorrowDate(LocalDate.now());
        record.setReturnDate(null);

        // Update the book's availability status
        book.setAvailable(false);
        bookRepository.save(book);

        // Save borrowing record in the repository
        borrowingRecordRepository.save(record);

        // Update patron's borrowed books list
        patron.incrementBorrowedBooksCount();
        patronRepository.save(patron);

        return record;
    }

    public BorrowingRecord returnBook(Long recordId) {
        BorrowingRecord record = borrowingRecordRepository.findById(recordId).orElse(null);
        if (record == null || record.getReturnDate() != null) {
            throw new IllegalStateException("Invalid borrowing record or book already returned");
        }

        // Update the return date
        record.setReturnDate(LocalDate.now());
        borrowingRecordRepository.save(record);

        // Update the book's availability status
        Book book = record.getBook();
        book.setAvailable(true);
        bookRepository.save(book);

        // Update patron's borrowed books list
        Patron patron = record.getPatron();
        patron.decrementBorrowedBooksCount();
        patronRepository.save(patron);

        return record;
    }

    public List<BorrowingRecord> getBorrowingHistory(Long patronId) {
        Patron patron = patronRepository.findById(patronId).orElse(null);
        if (patron == null) {
            throw new IllegalArgumentException("Patron not found");
        }
        return borrowingRecordRepository.findAll().stream()
                .filter(record -> record.getPatron().getId().equals(patronId))
                .toList();
    }

    public List<BorrowingRecord> getOverDueBooks() {
        LocalDate today = LocalDate.now();
        return borrowingRecordRepository.findAll().stream()
                .filter(record -> record.getReturnDate() == null && record.getDueDate().isBefore(today))
                .toList();
    }
}
