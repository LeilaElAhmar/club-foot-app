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
public class PendingUserDTO {

    private Long id;
    private String email;
    private String nom;
    private String prenom;
    private User.Role role;
    private User.UserStatus status;
    private LocalDateTime dateInscription;

    // Role-specific details
    private String matricule;
    private String categorie;
    private String cin;
    private String diplomes;
}
