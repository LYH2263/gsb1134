package com.stray.repository;

import com.stray.entity.StrayAnimal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StrayAnimalRepository extends JpaRepository<StrayAnimal, Long> {
    long countByAdoptionStatus(String adoptionStatus);
}
