package com.example.library.service;

import com.example.library.entity.Loan;
import com.example.library.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public Optional<Loan> findById(Long id) {
        return loanRepository.findById(id);
    }

    public Loan save(Loan loan) {
        return loanRepository.save(loan);
    }

    public Loan update(Long id, Loan loanDetails) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + id));

        loan.setBook(loanDetails.getBook());
        loan.setMember(loanDetails.getMember());
        loan.setLoanDate(loanDetails.getLoanDate());
        loan.setDueDate(loanDetails.getDueDate());
        loan.setReturnDate(loanDetails.getReturnDate());
        loan.setEmployee(loanDetails.getEmployee());

        return loanRepository.save(loan);
    }

    public void deleteById(Long id) {
        loanRepository.deleteById(id);
    }
}