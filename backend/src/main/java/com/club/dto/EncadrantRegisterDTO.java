package com.club.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EncadrantRegisterDTO {

    // User fields
    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    private String password;

    // Encadrant fields
    @Pattern(regexp = "^[A-Z0-9]+$", message = "Le matricule doit contenir uniquement des lettres majuscules et des chiffres")
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    @Pattern(regexp = "^[A-Z]{1,2}[0-9]+$", message = "Format CIN invalide")
    private String cin;

    private String diplomes;

    @PositiveOrZero(message = "Le salaire doit être positif ou zéro")
    private Double salaire;

    private LocalDate dateAdmission;
}
