package com.club.dto;

import com.club.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PendingUserDetailsDTO {

    private Long userId;
    private String email;
    private User.Role role;
    private User.UserStatus status;
    private LocalDateTime createdAt;
    private Profile profile;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Profile {
        // Common fields
        private String nom;
        private String prenom;
        private String dateNaissance;
        private String telephone;

        // JOUEUR specific fields
        private String matricule;
        private String lieuNaissance;
        private String cinParent;
        private String telephoneParent;
        private String categorie;
        private String numeroCategorie;
        private String photo;

        // ENCADRANT specific fields
        private String cin;
        private String diplomes;
        private Double salaire;
        private String dateAdmission;
        private String fichePaiement;

        // ADHERENT specific fields
        private String emailContact;
    }
}