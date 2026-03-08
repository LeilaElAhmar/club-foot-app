package com.club.controller;

import com.club.dto.PendingUserDetailsDTO;
import com.club.model.User;
import com.club.model.Player;
import com.club.model.Joueur;
import com.club.model.Encadrant;
import com.club.model.Adherent;
import com.club.service.NotificationService;
import com.club.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin/users")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    @Autowired
    private UserService userService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/pending-details")
    public ResponseEntity<List<PendingUserDetailsDTO>> getPendingUsersWithDetails() {
        List<User> pendingUsers = userService.findByStatus(User.UserStatus.PENDING);
        List<PendingUserDetailsDTO> pendingDetails = pendingUsers.stream()
                .map(this::convertToPendingUserDetailsDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(pendingDetails);
    }

    @GetMapping("/all")
    public ResponseEntity<List<PendingUserDetailsDTO>> getAllUsersWithDetails() {
        List<User> allUsers = userService.getAllUsers();
        List<PendingUserDetailsDTO> allDetails = allUsers.stream()
                .map(this::convertToPendingUserDetailsDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(allDetails);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<String> approveUser(@PathVariable Long id) {
        Optional<User> userOpt = userService.findById(id);

        if (!userOpt.isPresent()) {
            return ResponseEntity.badRequest().body("Utilisateur non trouvé");
        }

        User user = userOpt.get();
        if (user.getStatus() != User.UserStatus.PENDING) {
            return ResponseEntity.badRequest().body("L'utilisateur n'est pas en attente de validation");
        }

        user.setStatus(User.UserStatus.APPROVED);
        userService.save(user);

        // Create notification for the user about approval
        notificationService.createNotification("Votre compte a été approuvé. Vous pouvez maintenant vous connecter.", user);

        return ResponseEntity.ok("Utilisateur approuvé avec succès");
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<String> rejectUser(@PathVariable Long id) {
        Optional<User> userOpt = userService.findById(id);

        if (!userOpt.isPresent()) {
            return ResponseEntity.badRequest().body("Utilisateur non trouvé");
        }

        User user = userOpt.get();
        if (user.getStatus() != User.UserStatus.PENDING) {
            return ResponseEntity.badRequest().body("L'utilisateur n'est pas en attente de validation");
        }

        user.setStatus(User.UserStatus.REJECTED);
        userService.save(user);

        // Create notification for the user about rejection
        notificationService.createNotification("Votre demande d'inscription a été rejetée.", user);

        return ResponseEntity.ok("Utilisateur rejeté avec succès");
    }

    private PendingUserDetailsDTO convertToPendingUserDetailsDTO(User user) {
        PendingUserDetailsDTO dto = PendingUserDetailsDTO.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .status(user.getStatus())
                .createdAt(user.getDateInscription())
                .profile(new PendingUserDetailsDTO.Profile())
                .build();

        // Set profile details based on user role
        PendingUserDetailsDTO.Profile profile = new PendingUserDetailsDTO.Profile();
        profile.setNom(user.getNom());
        profile.setPrenom(user.getPrenom());
        profile.setDateNaissance(user.getDateNaissance());
        profile.setTelephone(user.getTelephone());

        // Set role-specific fields
        switch (user.getRole()) {
            case JOUEUR:
                if (user.getPlayer() != null) {
                    // For Player model (used for registrations)
                    Player player = user.getPlayer();
                    profile.setMatricule(player.getMatricule());
                    profile.setLieuNaissance(player.getLieuNaissance());
                    profile.setCinParent(player.getCinParent());
                    profile.setTelephoneParent(player.getTelephoneParent());
                    profile.setCategorie(player.getCategorie());
                    profile.setNumeroCategorie(player.getNumeroCategorie());
                    profile.setPhoto(player.getPhotoProfil());
                } else if (user.getJoueur() != null) {
                    // For Joueur model (fallback)
                    Joueur joueur = user.getJoueur();
                    // Joueur model doesn't have matricule, using poste as category
                    profile.setCategorie(joueur.getPoste()); // Using poste as category
                    profile.setPhoto(joueur.getPhoto());
                }
                break;
            case ENCADRANT:
                if (user.getEncadrant() != null) {
                    Encadrant encadrant = user.getEncadrant();
                    profile.setCin(encadrant.getCin());
                    profile.setDiplomes(encadrant.getDiplomes());
                    profile.setSalaire(encadrant.getSalaire());
                    // Convert LocalDate to String for compatibility
                    if (encadrant.getDateAdmission() != null) {
                        profile.setDateAdmission(encadrant.getDateAdmission().toString());
                    }
                    profile.setFichePaiement(encadrant.getFichePaiement());
                }
                break;
            case ADHERENT:
                if (user.getAdherent() != null) {
                    profile.setEmailContact(user.getAdherent().getEmailContact());
                }
                break;
        }

        dto.setProfile(profile);
        return dto;
    }
}