package com.bhavya.budgetservice.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bhavya.budgetservice.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
    List<Transaction> findByUserIdAndCategoryId(Long userId, Long categoryId);
    List<Transaction> findByUserIdAndAmountBetween(Long userId, Double lessAmount, Double greaterAmount);
    List<Transaction> findByUserIdAndDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
    List<Transaction> findByUserIdAndStatus(Long userId, String status);
    List<Transaction> findByUserIdAndCategoryIdAndAmountBetween(Long userId, Long categoryId, Double lessAmount, Double greaterAmount);
    List<Transaction> findByUserIdAndCategoryIdAndDateBetween(Long userId, Long categoryId, LocalDate startDate, LocalDate endDate);
    void deleteByUserId(Long userId);
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.userId = :userId AND t.date BETWEEN :start AND :end")
    Double sumByUserAndDateRange(@Param("userId") Long userId, @Param("start") LocalDate start, @Param("end") LocalDate end);
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.userId = :userId AND t.category.id = :categoryId AND t.date BETWEEN :start AND :end")
    Double sumByUserAndDateRangeAndCategory(@Param("userId") Long userId, @Param("category") Long categoryId, @Param("start") LocalDate start, @Param("end") LocalDate end);
}