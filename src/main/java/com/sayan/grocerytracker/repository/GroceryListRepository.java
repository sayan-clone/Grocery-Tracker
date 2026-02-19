package com.sayan.grocerytracker.repository;

import com.sayan.grocerytracker.entity.GroceryList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroceryListRepository extends JpaRepository<GroceryList, Long> {

    Optional<GroceryList> findByFamilyIdAndMonthAndYear(
            Long familyId,
            int month,
            int year
    );
}
