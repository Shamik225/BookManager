package com.shamik.bookmanager.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shamik.bookmanager.models.BorrowingRecord;
import com.shamik.bookmanager.services.BorrowingRecordService;

@RestController
public class BorrowingRecordController {
    
    private final BorrowingRecordService borrowingRecordService;

    public BorrowingRecordController(BorrowingRecordService borrowingRecordService) {
        this.borrowingRecordService = borrowingRecordService;
    }

    @PostMapping("/api/borrow")
    public void borrowBook(@PathVariable Long patronId, Long bookId) {
        borrowingRecordService.borrowBook(patronId, bookId);
    }

    @PutMapping("/api/return/{recordId}")
    public void returnBook(@PathVariable Long recordId) {
        borrowingRecordService.returnBook(recordId);
    }

    @GetMapping("/api/borrow/patron/{patronId}")
    public List<BorrowingRecord> getBorrowedBooksByPatron(@PathVariable Long patronId) {
        return borrowingRecordService.getBorrowingHistory(patronId);
    }

    @GetMapping("/api/borrow/overdue")
    public List<BorrowingRecord> getOverdueBooks() {
        return borrowingRecordService.getOverDueBooks();
    }
    
}
