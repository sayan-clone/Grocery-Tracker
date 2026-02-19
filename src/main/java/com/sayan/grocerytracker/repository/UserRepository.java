package com.sayan.grocerytracker.repository;

import com.sayan.grocerytracker.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {

    List<AppUser> findByFamilyId(Long familyId);

    Optional<AppUser> findByEmail(String email);
}
