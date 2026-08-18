package com.bhavya.budgetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhavya.budgetservice.model.Budget;
import java.util.List;

public interface BudgetRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByUserId(Long userId);
    List<Budget> findByUserIdAndCategoryId(Long userId, Long categoryId);
    void deleteByUserId(Long userId);
    void deleteByUserIdAndId(Long userId, Long id);
    List<Budget> findByUserIdAndIsActive(Long userId, boolean isActive);
    List<Budget> findByUserIdAndCategoryIdAndIsActive(Long userId, Long categoryId, boolean isActive);
    List<Budget> findByUserIdAndIntervalTypeAndIsActive(Long userId, String intervalType, boolean isActive);
}