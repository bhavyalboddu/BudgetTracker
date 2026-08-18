package com.bhavya.budgetservice.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import com.bhavya.budgetservice.service.TransactionService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bhavya.budgetservice.model.Transaction;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.time.LocalDate;

import com.bhavya.budgetservice.dto.TransactionDTO;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/user/{userId}")
    public List<Transaction> getTransactionsByUserId(@PathVariable Long userId) {
        return transactionService.getTransactionsByUserId(userId);
    }

    @GetMapping("/user/{userId}/category/{categoryId}")
    public List<Transaction> getTransactionsByUserIdAndCategoryId(@PathVariable Long userId, @PathVariable Long categoryId) {
        return transactionService.getTransactionsByUserIdAndCategoryId(userId, categoryId);
    }

    @PostMapping("/transaction")
    public Transaction createTransaction(@RequestBody TransactionDTO transaction) {
        return transactionService.createTransaction(transaction);
    }

    @GetMapping("/transaction/{transactionId}")
    public Transaction getTransactionById(@PathVariable Long transactionId) {
        return transactionService.getTransactionById(transactionId);
    }

    @DeleteMapping("/transaction/{transactionId}")
    public void deleteTransaction(@PathVariable Long transactionId) {
        transactionService.deleteTransaction(transactionId);
    }

    @DeleteMapping("/user/{userId}")
    public void deleteTransactionsByUserId(@PathVariable Long userId) {
        transactionService.deleteTransactionsByUserId(userId);
    }

    @PutMapping("/transaction/{transactionId}")
    public Transaction updateTransaction(@PathVariable Long transactionId, @RequestBody Transaction updatedTransaction) {
        return transactionService.updateTransaction(transactionId, updatedTransaction);
    }

    @GetMapping("/amount/{userId}")
    public List<Transaction> getTransactionsByUserIdAndAmountBetween(@PathVariable Long userId, @RequestParam Double lessAmount, @RequestParam Double greaterAmount) {
        return transactionService.getTransactionsByUserIdAndAmountBetween(userId, lessAmount, greaterAmount);
    }

    @GetMapping("/amount/{userId}/category/{categoryId}")
    public List<Transaction> getTransactionsByUserIdAndCategoryIdAndAmountBetween(@PathVariable Long userId, @PathVariable Long categoryId, @RequestParam Double lessAmount, @RequestParam Double greaterAmount) {
        return transactionService.getTransactionsByUserIdAndCategoryIdAndAmountBetween(userId, categoryId, lessAmount, greaterAmount);
    }

    @GetMapping("/date/{userId}/category/{categoryId}")
    public List<Transaction> getTransactionsByUserIdAndCategoryIdAndDateBetween(@PathVariable Long userId, @PathVariable Long categoryId, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getTransactionsByUserIdAndCategoryIdAndDateBetween(userId, categoryId, startDate, endDate);
    }

    @GetMapping("/status/{userId}")
    public List<Transaction> getTransactionsByUserIdAndStatus(@PathVariable Long userId, @RequestParam String status) {
        return transactionService.getTransactionsByUserIdAndStatus(userId, status);
    }

    @GetMapping("/date/{userId}")
    public List<Transaction> getTransactionsByUserIdAndDateBetween(@PathVariable Long userId, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getTransactionsByUserIdAndDateBetween(userId, startDate, endDate);
    }

    @GetMapping("/sum/{userId}")
    public Double getBudgetSumByUserIdAndDateRange(@PathVariable Long userId, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getBudgetSumByUserIdAndDateRange(userId, startDate, endDate);
    }

    @GetMapping("/sum/user/{userId}/category/{categoryId}")
    public Double getBudgetSumByUserIdAndDateRangeAndCategory(@PathVariable Long userId, @PathVariable Long categoryId, @RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        return transactionService.getBudgetSumByUserIdAndDateRangeAndCategory(userId, categoryId, startDate, endDate);
    }
}