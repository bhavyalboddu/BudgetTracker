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
public class TransactionDTO {
    private Long userId;
    private String name;
    private double amount;
    private LocalDate date;
    private String status;
    private Long category;
}