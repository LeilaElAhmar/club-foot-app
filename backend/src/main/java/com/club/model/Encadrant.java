package com.club.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "encadrants")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Encadrant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true)
    private String matricule;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    private String cin;

    private String diplomes;

    private Double salaire;

    @Column(name = "date_admission")
    private LocalDate dateAdmission;

    @Column(name = "fiche_paiement")
    private String fichePaiement;

    @Builder.Default
    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();

    @Builder.Default
    @Column(name = "updated_at")
    private LocalDate updatedAt = LocalDate.now();
}
