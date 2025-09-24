package com.shamik.bookmanager.models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Patron {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String memberId;

    @NotNull(message = "First Name cannot be null")
    private String firstName;

    @NotNull(message = "Last Name cannot be null")
    private String lastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Column(unique = true, nullable = false)
    private String email;

    private String phone;
    private LocalDate registrationDate;

    private List<BorrowingRecord> borrowedBooks;
    private int maxBorrowLimit = 5;

    public int getBorrowedBooksCount() {
        return borrowedBooks != null ? borrowedBooks.size() : 0;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void incrementBorrowedBooksCount() {
        if (borrowedBooks != null && borrowedBooks.size() < maxBorrowLimit) {
            borrowedBooks.add(null);
        }
    }

    public void decrementBorrowedBooksCount() {
        if (borrowedBooks != null && !borrowedBooks.isEmpty()) {
            borrowedBooks.remove(borrowedBooks.size() - 1);
        }
    }
}
