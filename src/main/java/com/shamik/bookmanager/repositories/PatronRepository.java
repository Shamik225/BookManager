package com.shamik.bookmanager.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.shamik.bookmanager.models.Patron;

@Repository
public interface PatronRepository extends JpaRepository<Patron, Long>{

    // Custom JPQL query
    @Query("SELECT p FROM Patron p WHERE p.email = :email")
    Patron findByEmail(String email);

    @Query("SELECT p FROM Patron p WHERE p.memberId = :memberId")
    Optional<Patron> findByMemberId(String memberId);
}
