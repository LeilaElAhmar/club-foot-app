package com.club.repository;

import com.club.model.Encadrant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EncadrantRepository extends JpaRepository<Encadrant, Long> {
    Optional<Encadrant> findByMatricule(String matricule);
    Optional<Encadrant> findByUserId(Long userId);
    Optional<Encadrant> findByCin(String cin);
    boolean existsByMatricule(String matricule);
    boolean existsByUserId(Long userId);
    boolean existsByCin(String cin);
}
