package com.bhavya.budgetservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bhavya.budgetservice.model.Category;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUserId(Long userId);
    void deleteByUserId(Long userId);
}