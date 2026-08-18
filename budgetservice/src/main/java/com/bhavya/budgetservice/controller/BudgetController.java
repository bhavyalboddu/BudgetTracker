package com.bhavya.budgetservice.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bhavya.budgetservice.service.BudgetService;
import com.bhavya.budgetservice.model.Budget;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.bhavya.budgetservice.dto.BudgetDTO;

@RestController
@RequestMapping("/budgets")
public class BudgetController {
    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @DeleteMapping("/user/{userId}")
    public void deleteBudgetsByUserId(@PathVariable Long userId) {
        budgetService.deleteBudgetsByUserId(userId);
    }

    @DeleteMapping("/user/{userId}/budget/{budgetId}")
    public void deleteBudgetsByUserIdAndId(@PathVariable Long userId, @PathVariable Long budgetId) {
        budgetService.deleteBudgetsByUserIdAndId(userId, budgetId);
    }

    @PostMapping("/budget")
    public Budget createBudget(@RequestBody BudgetDTO budget) {
        return budgetService.createBudget(budget);
    }

    @PostMapping("/budget/{budgetId}")
    public Budget updateBudget(@PathVariable Long budgetId, @RequestBody Budget updatedBudget) {
        return budgetService.updateBudget(budgetId, updatedBudget);
    }

    @GetMapping("/budget/{budgetId}")
    public Budget getBudgetById(@PathVariable Long budgetId) {      
        return budgetService.getBudgetById(budgetId);
    }

    @GetMapping("/user/{userId}")
    public List<Budget> getBudgetsByUserId(@PathVariable Long userId) {
        return budgetService.getBudgetsByUserId(userId);
    }

    @GetMapping("/user/{userId}/category/{categoryId}")
    public List<Budget> getBudgetsByUserIdAndCategoryId(@PathVariable Long userId, @PathVariable Long categoryId) {
        return budgetService.getBudgetsByUserIdAndCategoryId(userId, categoryId);
    }

    @GetMapping("/user/{userId}/active/{isActive}")
    public List<Budget> getBudgetsByUserIdAndIsActive(@PathVariable Long userId, @PathVariable boolean isActive) {
        return budgetService.getBudgetsByUserIdAndIsActive(userId, isActive);
    }

    @GetMapping("/user/{userId}/category/{categoryId}/active")
    public List<Budget> getBudgetsByUserIdAndCategoryIdAndIsActive(@PathVariable Long userId, @PathVariable Long categoryId, @RequestParam boolean isActive) {
        return budgetService.getBudgetsByUserIdAndCategoryIdAndIsActive(userId, categoryId, isActive);
    }

    @GetMapping("/user/{userId}/active")
    public List<Budget> getBudgetsByUserIdAndIntervalTypeAndIsActive(@PathVariable Long userId, @RequestParam String intervalType, @RequestParam boolean isActive) {
        return budgetService.getBudgetsByUserIdAndIntervalTypeAndIsActive(userId, intervalType, isActive);
    }
}
