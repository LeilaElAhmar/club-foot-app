package com.club.repository;

import com.club.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findByMatricule(String matricule);
    Optional<Player> findByUserId(Long userId);
    boolean existsByMatricule(String matricule);
    boolean existsByUserId(Long userId);
}
