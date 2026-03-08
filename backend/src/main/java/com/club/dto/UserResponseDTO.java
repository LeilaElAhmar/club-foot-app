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
public class UserResponseDTO {

    private Long id;
    private String email;
    private String nom;
    private String prenom;
    private String telephone;
    private String photo;
    private User.Role role;
    private User.UserStatus status;
    private LocalDateTime dateInscription;
    private LocalDateTime derniereConnexion;

    // Role-specific info
    private PlayerInfoDTO playerInfo;
    private EncadrantInfoDTO encadrantInfo;
    private AdherentInfoDTO adherentInfo;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PlayerInfoDTO {
        private String matricule;
        private String categorie;
        private String numeroCategorie;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EncadrantInfoDTO {
        private String matricule;
        private String cin;
        private String diplomes;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AdherentInfoDTO {
        private String matricule;
    }
}
