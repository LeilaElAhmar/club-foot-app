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
public class PlayerRegisterDTO {

    // User fields
    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères")
    private String password;

    // Player fields
    @NotBlank(message = "Le matricule est obligatoire")
    @Pattern(regexp = "^[A-Z0-9]+$", message = "Le matricule doit contenir uniquement des lettres majuscules et des chiffres")
    private String matricule;

    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    @NotBlank(message = "Le lieu de naissance est obligatoire")
    private String lieuNaissance;

    @Pattern(regexp = "^0[5-7][0-9]{8}$", message = "Format de téléphone invalide (ex: 0612345678)")
    private String telephone;

    @Pattern(regexp = "^[A-Z]{1,2}[0-9]+$", message = "Format CIN parent invalide")
    private String cinParent;

    @Pattern(regexp = "^0[5-7][0-9]{8}$", message = "Format de téléphone parent invalide")
    private String telephoneParent;

    @NotBlank(message = "La catégorie est obligatoire")
    private String categorie;

    private String numeroCategorie;
}
