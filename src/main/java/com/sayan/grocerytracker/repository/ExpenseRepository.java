package com.sayan.grocerytracker.repository;

import com.sayan.grocerytracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("""
        SELECT e
        FROM Expense e
        JOIN e.groceryItem gi
        JOIN gi.groceryList gl
        WHERE gl.family.id = :familyId
          AND gl.month = :month
          AND gl.year = :year
    """)
    List<Expense> findMonthlyExpenses(
            @Param("familyId") Long familyId,
            @Param("month") int month,
            @Param("year") int year
    );
}
