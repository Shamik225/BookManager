package com.shamik.bookmanager.services;

import java.util.List;

import com.shamik.bookmanager.models.Patron;
import com.shamik.bookmanager.repositories.PatronRepository;

public class PatronService {
    
    private final PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public List<Patron> getAllPatrons() {
        return patronRepository.findAll();
    }

    public Patron getPatronById(Long id) {
        return patronRepository.findById(id).orElse(null);
    }

    public Patron getPatronByMemberId(String memeberId) {
        return patronRepository.findByMemberId(memeberId).orElse(null);
    }

    public Patron addPatron(Patron patron) {
        return patronRepository.save(patron);
    }

    public Patron updatePatron(Long id, Patron patronDetails) {
        Patron patron = getPatronById(id);
        if (patron != null) {
            patron.setFirstName(patronDetails.getFirstName());
            patron.setLastName(patronDetails.getLastName());
            patron.setEmail(patronDetails.getEmail());
            patron.setMemberId(patronDetails.getMemberId());
            return patronRepository.save(patron);
        }
        return null;
    }

    public void deletePatron(Long id) {
        patronRepository.deleteById(id);
    }
}
