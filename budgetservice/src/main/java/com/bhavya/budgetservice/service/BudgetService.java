package com.bhavya.budgetservice.service;

import org.springframework.stereotype.Service;
import com.bhavya.budgetservice.model.Budget;
import com.bhavya.budgetservice.repository.BudgetRepository;
import java.util.List;
import com.bhavya.budgetservice.dto.BudgetDTO;
import com.bhavya.budgetservice.repository.CategoryRepository;
import com.bhavya.budgetservice.model.Category; 

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public BudgetService(BudgetRepository budgetRepository, CategoryRepository categoryRepository) {
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
    }

    public void deleteBudgetsByUserId(Long userId) {
        budgetRepository.deleteByUserId(userId);
    }

    public void deleteBudgetsByUserIdAndId(Long userId, Long id) {
        budgetRepository.deleteByUserIdAndId(userId, id);
    }

    public Budget createBudget(BudgetDTO budget) {
        Budget b = new Budget();
        Category c = categoryRepository.findById(budget.getCategory()).orElse(null);
        b.setUserId(budget.getUserId());
        b.setBudgetCap(budget.getBudgetCap());
        b.setStartDate(budget.getStartDate());
        b.setEndDate(budget.getEndDate());
        b.setAnchorDate(budget.getAnchorDate());
        b.setIntervalType(budget.getIntervalType());
        b.setActive(budget.isActive());
        b.setCategory(c);
        return budgetRepository.save(b);
    }

    public Budget updateBudget(Long budgetId, Budget updatedBudget) {
        Budget existingBudget = budgetRepository.findById(budgetId).orElse(null);
        if (existingBudget != null) {
            existingBudget.setCategory(updatedBudget.getCategory());
            existingBudget.setBudgetCap(updatedBudget.getBudgetCap());
            existingBudget.setAnchorDate(updatedBudget.getAnchorDate());
            existingBudget.setStartDate(updatedBudget.getStartDate());
            existingBudget.setEndDate(updatedBudget.getEndDate());
            existingBudget.setIntervalType(updatedBudget.getIntervalType());
            return budgetRepository.save(existingBudget);
        }
        return null;
    }

    public Budget getBudgetById(Long budgetId) {
        return budgetRepository.findById(budgetId).orElse(null);
    }

    public List<Budget> getBudgetsByUserId(Long userId) {
        return budgetRepository.findByUserId(userId);
    }

    public List<Budget> getBudgetsByUserIdAndCategoryId(Long userId, Long categoryId) {
        return budgetRepository.findByUserIdAndCategoryId(userId, categoryId);
    }

    public List<Budget> getBudgetsByUserIdAndIsActive(Long userId, boolean isActive) {
        return budgetRepository.findByUserIdAndIsActive(userId, isActive);
    }

    public List<Budget> getBudgetsByUserIdAndCategoryIdAndIsActive(Long userId, Long categoryId, boolean isActive) {
        return budgetRepository.findByUserIdAndCategoryIdAndIsActive(userId, categoryId, isActive);
    }

    public List<Budget> getBudgetsByUserIdAndIntervalTypeAndIsActive(Long userId, String intervalType, boolean isActive) {
        return budgetRepository.findByUserIdAndIntervalTypeAndIsActive(userId, intervalType, isActive);
    }
}