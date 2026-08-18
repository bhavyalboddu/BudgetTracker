package com.bhavya.budgetservice.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BudgetDTO {
    private Long userId;
    private Long category;
    private double budgetCap;
    private LocalDate anchorDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private String intervalType;
    private boolean isActive;
}