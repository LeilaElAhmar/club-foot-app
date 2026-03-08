package com.club.controller;

import com.club.dto.*;
import com.club.model.User;
import com.club.repository.UserRepository;
import com.club.service.AuthService;
import com.club.service.NotificationService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthService authService;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private NotificationService notificationService;

    // ==================== REGISTRATION ====================

    // Endpoint générique pour compatibilité avec l'ancienne inscription
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Object> userData) {
        logger.info("Inscription via endpoint générique. Données reçues: {}", userData);
        try {
            // Essayer différents noms de champs pour la compatibilité
            String email = getStringValue(userData, "email");
            String password = getStringValue(userData, "password", "motDePasse", "mot_de_passe");
            String nom = getStringValue(userData, "nom", "name", "lastName", "last_name", "familyName");
            String prenom = getStringValue(userData, "prenom", "firstName", "first_name", "givenName");
            String telephone = getStringValue(userData, "telephone", "phone", "tel", "mobile");
            String roleStr = getStringValue(userData, "role");
            
            logger.info("Extrait - email: {}, nom: {}, prenom: {}, role: {}", email, nom, prenom, roleStr);
            
            // Validation
            if (email == null || email.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Email requis"));
            }
            if (password == null || password.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Mot de passe requis"));
            }
            if (nom == null || nom.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Nom requis"));
            }
            
            // Valider et parser le rôle
            User.Role role;
            try {
                role = User.Role.valueOf(roleStr != null ? roleStr : "INSCRIT");
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(Map.of("error", "Rôle invalide. Rôles autorisés : ADMIN, ENCADRANT, ADHERENT, JOUEUR, INSCRIT"));
            }
            
            // Créer l'utilisateur avec le rôle spécifié et status PENDING
            User user = User.builder()
                    .email(email)
                    .password(passwordEncoder.encode(password))
                    .nom(nom)
                    .prenom(prenom != null ? prenom : "")
                    .telephone(telephone != null ? telephone : "")
                    .role(role)
                    .status(User.UserStatus.PENDING)
                    .actif(true)
                    .dateInscription(LocalDateTime.now())
                    .build();
            
            user = userRepository.save(user);
            
            // Create notification for admin
            notificationService.createRegistrationNotification(user);
            
            // Construire la réponse sans token
            Map<String, Object> response = Map.of(
                "id", user.getId(),
                "email", user.getEmail(),
                "nom", user.getNom(),
                "prenom", user.getPrenom(),
                "role", user.getRole().name(),
                "status", user.getStatus().name(),
                "message", "Inscription réussie. Votre compte est en attente de validation."
            );
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Erreur d'inscription: {}", e.getMessage(), e);
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    // Méthode utilitaire pour récupérer une valeur avec plusieurs noms de champs possibles
    private String getStringValue(Map<String, Object> data, String... keys) {
        for (String key : keys) {
            Object value = data.get(key);
            if (value != null) {
                return value.toString();
            }
        }
        return null;
    }

    @PostMapping("/register/player")
    public ResponseEntity<UserResponseDTO> registerPlayer(@Valid @RequestBody PlayerRegisterDTO dto) {
        logger.info("Inscription d'un nouveau joueur: {}", dto.getEmail());
        UserResponseDTO response = authService.registerPlayer(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register/encadrant")
    public ResponseEntity<UserResponseDTO> registerEncadrant(@Valid @RequestBody EncadrantRegisterDTO dto) {
        logger.info("Inscription d'un nouvel encadrant: {}", dto.getEmail());
        UserResponseDTO response = authService.registerEncadrant(dto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register/adherent")
    public ResponseEntity<UserResponseDTO> registerAdherent(@Valid @RequestBody AdherentRegisterDTO dto) {
        logger.info("Inscription d'un nouvel adhérent: {}", dto.getEmail());
        UserResponseDTO response = authService.registerAdherent(dto);
        return ResponseEntity.ok(response);
    }

    // ==================== LOGIN ====================

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        
        if (email == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email et mot de passe requis"));
        }
        
        logger.debug("Tentative de connexion pour: {}", email);
        
        try {
            LoginRequestDTO dto = LoginRequestDTO.builder()
                    .email(email)
                    .password(password)
                    .build();
            LoginResponseDTO response = authService.login(dto);
            logger.info("Connexion réussie pour: {}", email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Erreur de connexion: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}