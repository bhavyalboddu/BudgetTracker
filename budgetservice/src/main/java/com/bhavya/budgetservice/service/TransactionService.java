package com.bhavya.budgetservice.service;

import org.springframework.stereotype.Service;
import com.bhavya.budgetservice.repository.TransactionRepository;
import com.bhavya.budgetservice.dto.TransactionDTO;
import com.bhavya.budgetservice.model.Transaction;
import java.util.List;
import java.time.LocalDate;
import com.bhavya.budgetservice.repository.CategoryRepository;
import com.bhavya.budgetservice.model.Category;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final CategoryRepository categoryRepository;

    public TransactionService(TransactionRepository transactionRepository, CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Transaction> getTransactionsByUserId(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    public List<Transaction> getTransactionsByUserIdAndCategoryId(Long userId, Long categoryId) {
        return transactionRepository.findByUserIdAndCategoryId(userId, categoryId);
    }

    public Transaction createTransaction(TransactionDTO dto) {
        Transaction transaction = new Transaction();
        transaction.setUserId(dto.getUserId());
        transaction.setName(dto.getName());
        transaction.setAmount(dto.getAmount());
        transaction.setDate(dto.getDate());
        transaction.setStatus(dto.getStatus());

        if (dto.getCategory() != null) {
            Category category = categoryRepository.findById(dto.getCategory()).orElse(null);
            if (category == null) {
                throw new RuntimeException("Category not found with the following ID: " + dto.getCategory());
            }
            transaction.setCategory(category);
        }

        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long transactionId) {
        transactionRepository.deleteById(transactionId);
    }

    public Transaction getTransactionById(Long transactionId) {
        return transactionRepository.findById(transactionId).orElse(null);
    }

    public Transaction updateTransaction(Long transactionId, Transaction updatedTransaction) {
        Transaction existingTransaction = transactionRepository.findById(transactionId).orElse(null);
        if (existingTransaction != null) {
            existingTransaction.setAmount(updatedTransaction.getAmount());
            existingTransaction.setCategory(updatedTransaction.getCategory());
            existingTransaction.setDate(updatedTransaction.getDate());
            existingTransaction.setStatus(updatedTransaction.getStatus());
            return transactionRepository.save(existingTransaction);
        }
        return null;
    }

    public void deleteTransactionsByUserId(Long userId) {
        transactionRepository.deleteByUserId(userId);
    }

    public List<Transaction> getTransactionsByUserIdAndAmountBetween(Long userId, Double lessAmount, Double greaterAmount) {
        return transactionRepository.findByUserIdAndAmountBetween(userId, lessAmount, greaterAmount);
    }

    public List<Transaction> getTransactionsByUserIdAndCategoryIdAndAmountBetween(Long userId, Long categoryId, Double lessAmount, Double greaterAmount) {
        return transactionRepository.findByUserIdAndCategoryIdAndAmountBetween(userId, categoryId, lessAmount, greaterAmount);
    }

    public List<Transaction> getTransactionsByUserIdAndCategoryIdAndDateBetween(Long userId, Long categoryId, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findByUserIdAndCategoryIdAndDateBetween(userId, categoryId, startDate, endDate);
    }

    public List<Transaction> getTransactionsByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.findByUserIdAndDateBetween(userId, startDate, endDate);
    }

    public List<Transaction> getTransactionsByUserIdAndStatus(Long userId, String status) {
        return transactionRepository.findByUserIdAndStatus(userId, status);
    }

    public Double getBudgetSumByUserIdAndDateRange(Long userId, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.sumByUserAndDateRange(userId, startDate, endDate);
    }

    public Double getBudgetSumByUserIdAndDateRangeAndCategory(Long userId, Long categoryId, LocalDate startDate, LocalDate endDate) {
        return transactionRepository.sumByUserAndDateRangeAndCategory(userId, categoryId, startDate, endDate);
    }
}