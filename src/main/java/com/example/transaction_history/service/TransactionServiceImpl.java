package com.example.transaction_history.service;

import com.example.transaction_history.model.Transaction;
import com.example.transaction_history.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository repo;

    @Override
    public Transaction create(Transaction transaction) {
        return repo.save(transaction);
    }

    @Override
    public Optional<Transaction> getById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Transaction> getAll() {
        return repo.findAll();
    }

    @Override
    public Transaction update(Long id, Transaction updatedTransaction) {
        return repo.findById(id).map(existing -> {
            existing.setDate(updatedTransaction.getDate());
            existing.setType(updatedTransaction.getType());
            existing.setCategory(updatedTransaction.getCategory());
            existing.setAmount(updatedTransaction.getAmount());
            existing.setDescription(updatedTransaction.getDescription());
            return repo.save(existing);
        }).orElse(null);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
