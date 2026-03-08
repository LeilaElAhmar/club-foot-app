package com.test.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/test")
@CrossOrigin(origins = "*")
public class TestController {

    // Store for mock users
    private static final Map<String, Map<String, Object>> mockUsers = new ConcurrentHashMap<>();
    
    // Initialize mock users
    static {
        Map<String, Object> adminUser = new HashMap<>();
        adminUser.put("id", 1L);
        adminUser.put("email", "admin@club.com");
        adminUser.put("password", "password123");
        adminUser.put("nom", "Admin");
        adminUser.put("prenom", "System");
        adminUser.put("role", "ADMIN");
        adminUser.put("status", "APPROVED");
        mockUsers.put("admin@club.com", adminUser);
        
        Map<String, Object> coachUser = new HashMap<>();
        coachUser.put("id", 2L);
        coachUser.put("email", "coach.gamondi@mas.ma");
        coachUser.put("password", "password123");
        coachUser.put("nom", "Gamondi");
        coachUser.put("prenom", "Miguel Angel");
        coachUser.put("role", "ENCADRANT");
        coachUser.put("status", "APPROVED");
        mockUsers.put("coach.gamondi@mas.ma", coachUser);
    }

    // Simple test endpoint
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now());
        response.put("message", "Backend is running");
        return ResponseEntity.ok(response);
    }

    // Mock pending users endpoint for testing
    @GetMapping("/pending-users")
    public ResponseEntity<List<Map<String, Object>>> getPendingUsers() {
        List<Map<String, Object>> users = new ArrayList<>();
        
        Map<String, Object> user1 = new HashMap<>();
        user1.put("id", 1L);
        user1.put("email", "joueur@test.com");
        user1.put("role", "JOUEUR");
        user1.put("status", "PENDING");
        user1.put("dateInscription", LocalDateTime.now().minusDays(2));
        user1.put("nom", "Dupont");
        user1.put("prenom", "Jean");
        user1.put("matricule", "J001");
        user1.put("categorie", "U15");
        users.add(user1);
        
        Map<String, Object> user2 = new HashMap<>();
        user2.put("id", 2L);
        user2.put("email", "encadrant@test.com");
        user2.put("role", "ENCADRANT");
        user2.put("status", "PENDING");
        user2.put("dateInscription", LocalDateTime.now().minusDays(1));
        user2.put("nom", "Martin");
        user2.put("prenom", "Pierre");
        user2.put("matricule", "E001");
        user2.put("cin", "AB123456");
        users.add(user2);
        
        return ResponseEntity.ok(users);
    }

    // Mock user details endpoint
    @GetMapping("/user-details/{id}")
    public ResponseEntity<Map<String, Object>> getUserDetails(@PathVariable Long id) {
        Map<String, Object> user = new HashMap<>();
        user.put("userId", id);
        user.put("email", "test@example.com");
        user.put("role", "JOUEUR");
        user.put("status", "PENDING");
        user.put("createdAt", LocalDateTime.now().minusDays(3));
        
        Map<String, Object> profile = new HashMap<>();
        profile.put("nom", "Test");
        profile.put("prenom", "User");
        profile.put("matricule", "T001");
        profile.put("dateNaissance", "2005-05-15");
        profile.put("lieuNaissance", "Paris");
        profile.put("telephone", "0612345678");
        profile.put("categorie", "U20");
        profile.put("emailContact", "test@example.com");
        
        user.put("profile", profile);
        
        return ResponseEntity.ok(user);
    }

    // Mock approve endpoint
    @PostMapping("/approve/{id}")
    public ResponseEntity<Map<String, Object>> approveUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User approved successfully");
        response.put("userId", id);
        response.put("status", "APPROVED");
        return ResponseEntity.ok(response);
    }

    // Mock reject endpoint
    @PostMapping("/reject/{id}")
    public ResponseEntity<Map<String, Object>> rejectUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "User rejected successfully");
        response.put("userId", id);
        response.put("status", "REJECTED");
        return ResponseEntity.ok(response);
    }
    
    // ==================== AUTHENTICATION ====================
    
    @PostMapping("/auth/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        
        if (email == null || password == null) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Email et mot de passe requis")
            );
        }
        
        Map<String, Object> user = mockUsers.get(email);
        if (user == null) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Email ou mot de passe incorrect")
            );
        }
        
        String storedPassword = (String) user.get("password");
        if (!password.equals(storedPassword)) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Email ou mot de passe incorrect")
            );
        }
        
        // Generate mock token
        String token = "mock-jwt-token-for-" + email + "-" + System.currentTimeMillis();
        
        // Build response
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("type", "Bearer");
        
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.get("id"));
        userInfo.put("email", user.get("email"));
        userInfo.put("nom", user.get("nom"));
        userInfo.put("prenom", user.get("prenom"));
        userInfo.put("role", user.get("role"));
        userInfo.put("status", user.get("status"));
        userInfo.put("photo", null);
        
        response.put("user", userInfo);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/auth/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, Object> userData) {
        String email = (String) userData.get("email");
        String password = (String) userData.get("password");
        String nom = (String) userData.get("nom");
        String prenom = (String) userData.get("prenom");
        String role = (String) userData.get("role");
        
        if (email == null || email.isEmpty()) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Email requis")
            );
        }
        
        if (mockUsers.containsKey(email)) {
            return ResponseEntity.badRequest().body(
                Map.of("error", "Email déjà utilisé")
            );
        }
        
        // Create new user
        Map<String, Object> newUser = new HashMap<>();
        long newId = mockUsers.size() + 1;
        newUser.put("id", newId);
        newUser.put("email", email);
        newUser.put("password", password);
        newUser.put("nom", nom != null ? nom : "");
        newUser.put("prenom", prenom != null ? prenom : "");
        newUser.put("role", role != null ? role : "INSCRIT");
        newUser.put("status", "PENDING");
        
        mockUsers.put(email, newUser);
        
        // Return success response
        Map<String, Object> response = new HashMap<>();
        response.put("id", newId);
        response.put("email", email);
        response.put("nom", nom);
        response.put("prenom", prenom);
        response.put("role", role);
        response.put("status", "PENDING");
        response.put("message", "Inscription réussie. En attente de validation.");
        
        return ResponseEntity.ok(response);
    }
}