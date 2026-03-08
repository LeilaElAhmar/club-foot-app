package com.club.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "adherents")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Adherent {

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

    private String telephone;

    @Column(name = "email_contact")
    private String emailContact;

    @Builder.Default
    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();

    @Builder.Default
    @Column(name = "updated_at")
    private LocalDate updatedAt = LocalDate.now();
}
