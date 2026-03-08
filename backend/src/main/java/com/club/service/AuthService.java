package com.club.service;

import com.club.dto.*;
import com.club.exception.PendingApprovalException;
import com.club.exception.RejectedException;
import com.club.model.*;
import com.club.repository.*;
import com.club.security.JwtUtil;
import com.club.service.NotificationService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PlayerRepository playerRepository;
    private final EncadrantRepository encadrantRepository;
    private final AdherentRepository adherentRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final NotificationService notificationService;

    public AuthService(
            UserRepository userRepository,
            PlayerRepository playerRepository,
            EncadrantRepository encadrantRepository,
            AdherentRepository adherentRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil,
            NotificationService notificationService) {
        this.userRepository = userRepository;
        this.playerRepository = playerRepository;
        this.encadrantRepository = encadrantRepository;
        this.adherentRepository = adherentRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.notificationService = notificationService;
    }

    // ==================== REGISTRATION ====================

    @Transactional
    public UserResponseDTO registerPlayer(PlayerRegisterDTO dto) {
        validateEmailNotExists(dto.getEmail());
        validateMatriculeNotExists(dto.getMatricule(), User.Role.JOUEUR);

        // Create User avec nom et prenom
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .role(User.Role.JOUEUR)
                .status(User.UserStatus.PENDING)
                .actif(true)
                .dateInscription(LocalDateTime.now())
                .build();
        user = userRepository.save(user);

        // Create Player
        Player player = Player.builder()
                .user(user)
                .matricule(dto.getMatricule())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .dateNaissance(dto.getDateNaissance())
                .lieuNaissance(dto.getLieuNaissance())
                .telephone(dto.getTelephone())
                .cinParent(dto.getCinParent())
                .telephoneParent(dto.getTelephoneParent())
                .categorie(dto.getCategorie())
                .numeroCategorie(dto.getNumeroCategorie())
                .build();
        playerRepository.save(player);

        // Create notification for admin
        notificationService.createRegistrationNotification(user);

        return mapToUserResponseDTO(user, player, null, null);
    }

    @Transactional
    public UserResponseDTO registerEncadrant(EncadrantRegisterDTO dto) {
        validateEmailNotExists(dto.getEmail());
        if (dto.getMatricule() != null) {
            validateMatriculeNotExists(dto.getMatricule(), User.Role.ENCADRANT);
        }
        if (dto.getCin() != null) {
            validateCinNotExists(dto.getCin());
        }

        // Create User avec nom et prenom
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .role(User.Role.ENCADRANT)
                .status(User.UserStatus.PENDING)
                .actif(true)
                .dateInscription(LocalDateTime.now())
                .build();
        user = userRepository.save(user);

        // Create Encadrant
        Encadrant encadrant = Encadrant.builder()
                .user(user)
                .matricule(dto.getMatricule())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .dateNaissance(dto.getDateNaissance())
                .cin(dto.getCin())
                .diplomes(dto.getDiplomes())
                .salaire(dto.getSalaire())
                .dateAdmission(dto.getDateAdmission())
                .build();
        encadrantRepository.save(encadrant);

        // Create notification for admin
        notificationService.createRegistrationNotification(user);

        return mapToUserResponseDTO(user, null, encadrant, null);
    }

    @Transactional
    public UserResponseDTO registerAdherent(AdherentRegisterDTO dto) {
        validateEmailNotExists(dto.getEmail());
        if (dto.getMatricule() != null) {
            validateMatriculeNotExists(dto.getMatricule(), User.Role.ADHERENT);
        }

        // Create User avec nom et prenom
        User user = User.builder()
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .role(User.Role.ADHERENT)
                .status(User.UserStatus.PENDING)
                .actif(true)
                .dateInscription(LocalDateTime.now())
                .build();
        user = userRepository.save(user);

        // Create Adherent
        Adherent adherent = Adherent.builder()
                .user(user)
                .matricule(dto.getMatricule())
                .nom(dto.getNom())
                .prenom(dto.getPrenom())
                .dateNaissance(dto.getDateNaissance())
                .telephone(dto.getTelephone())
                .build();
        adherentRepository.save(adherent);

        // Create notification for admin
        notificationService.createRegistrationNotification(user);

        return mapToUserResponseDTO(user, null, null, adherent);
    }

    // ==================== LOGIN ====================

    public LoginResponseDTO login(LoginRequestDTO dto) {
        // Find user by email
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Email ou mot de passe incorrect"));

        // Check password - TEMPORAIREMENT: accepte clair ou encodé
        String providedPassword = dto.getPassword();
        String storedPassword = user.getPassword();
        
        boolean passwordMatches = false;
        
        // Check if stored password is BCrypt encoded (starts with $2a$)
        if (storedPassword != null && storedPassword.startsWith("$2a$")) {
            passwordMatches = passwordEncoder.matches(providedPassword, storedPassword);
        } else {
            // Plain text comparison for legacy passwords
            passwordMatches = providedPassword.equals(storedPassword);
        }
        
        if (!passwordMatches) {
            throw new BadCredentialsException("Email ou mot de passe incorrect");
        }

        // Check status - ACTIVÉ : Seuls les utilisateurs APPROVED peuvent se connecter
        if (user.getStatus() != User.UserStatus.APPROVED) {
            String message = switch (user.getStatus()) {
                case PENDING -> "Votre compte est en attente de validation par un administrateur";
                case REJECTED -> "Votre compte a été rejeté. Contactez l'administration";
                default -> "Statut de compte invalide";
            };
            throw new RuntimeException(message);
        }

        // Update last login
        user.setDerniereConnexion(LocalDateTime.now());
        userRepository.save(user);

        // Generate token
        String token = jwtUtil.generateToken(user);

        // Build response
        return LoginResponseDTO.builder()
                .token(token)
                .user(LoginResponseDTO.UserInfoDTO.builder()
                        .id(user.getId())
                        .email(user.getEmail())
                        .nom(user.getNom())
                        .prenom(user.getPrenom())
                        .role(user.getRole())
                        .status(user.getStatus())
                        .photo(user.getPhoto())
                        .build())
                .build();
    }

    // ==================== VALIDATION ====================

    private void validateEmailNotExists(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Cet email est déjà utilisé");
        }
    }

    private void validateMatriculeNotExists(String matricule, User.Role role) {
        boolean exists = switch (role) {
            case JOUEUR -> playerRepository.existsByMatricule(matricule);
            case ENCADRANT -> encadrantRepository.existsByMatricule(matricule);
            case ADHERENT -> adherentRepository.existsByMatricule(matricule);
            default -> false;
        };
        if (exists) {
            throw new RuntimeException("Ce matricule est déjà utilisé");
        }
    }

    private void validateCinNotExists(String cin) {
        if (encadrantRepository.existsByCin(cin)) {
            throw new RuntimeException("Ce CIN est déjà utilisé");
        }
    }

    // ==================== MAPPERS ====================

    private UserResponseDTO mapToUserResponseDTO(User user, Player player, Encadrant encadrant, Adherent adherent) {
        UserResponseDTO.UserResponseDTOBuilder builder = UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .nom(player != null ? player.getNom() : (encadrant != null ? encadrant.getNom() : adherent.getNom()))
                .prenom(player != null ? player.getPrenom() : (encadrant != null ? encadrant.getPrenom() : adherent.getPrenom()))
                .telephone(player != null ? player.getTelephone() : (adherent != null ? adherent.getTelephone() : null))
                .photo(user.getPhoto())
                .role(user.getRole())
                .status(user.getStatus())
                .dateInscription(user.getDateInscription())
                .derniereConnexion(user.getDerniereConnexion());

        if (player != null) {
            builder.playerInfo(UserResponseDTO.PlayerInfoDTO.builder()
                    .matricule(player.getMatricule())
                    .categorie(player.getCategorie())
                    .numeroCategorie(player.getNumeroCategorie())
                    .build());
        }

        if (encadrant != null) {
            builder.encadrantInfo(UserResponseDTO.EncadrantInfoDTO.builder()
                    .matricule(encadrant.getMatricule())
                    .cin(encadrant.getCin())
                    .diplomes(encadrant.getDiplomes())
                    .build());
        }

        if (adherent != null) {
            builder.adherentInfo(UserResponseDTO.AdherentInfoDTO.builder()
                    .matricule(adherent.getMatricule())
                    .build());
        }

        return builder.build();
    }
}
