package com.club.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.club.model.Joueur;
import com.club.model.Encadrant;
import com.club.model.Adherent;
import com.club.model.Player;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    private String telephone;

    private String adresse;

    @Column(name = "date_naissance")
    private String dateNaissance;

    private String photo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.INSCRIT;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status = UserStatus.PENDING;

    @Column(nullable = false)
    private Boolean actif = true;

    @Column(name = "date_inscription")
    private LocalDateTime dateInscription = LocalDateTime.now();

    @Column(name = "derniere_connexion")
    private LocalDateTime derniereConnexion;

    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.LAZY)
    private Joueur joueur;

    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.LAZY)
    private Player player;

    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.LAZY)
    private Encadrant encadrant;

    @JsonIgnore
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.LAZY)
    private Adherent adherent;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(String dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }

    public LocalDateTime getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDateTime dateInscription) {
        this.dateInscription = dateInscription;
    }

    public LocalDateTime getDerniereConnexion() {
        return derniereConnexion;
    }

    public void setDerniereConnexion(LocalDateTime derniereConnexion) {
        this.derniereConnexion = derniereConnexion;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public Encadrant getEncadrant() {
        return encadrant;
    }

    public void setEncadrant(Encadrant encadrant) {
        this.encadrant = encadrant;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Adherent getAdherent() {
        return adherent;
    }

    public void setAdherent(Adherent adherent) {
        this.adherent = adherent;
    }

    // UserDetails implementation
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public enum Role {
        ADMIN,
        ENCADRANT,
        ADHERENT,
        JOUEUR,
        INSCRIT  // Nouveaux inscrits en attente de validation
    }

    public enum UserStatus {
        PENDING,
        APPROVED,
        REJECTED
    }
    
    // Constructors
    public User() {}
    
    public User(Long id, String email, String password, String nom, String prenom, 
                String telephone, String adresse, String dateNaissance, String photo, 
                Role role, UserStatus status, Boolean actif, LocalDateTime dateInscription, 
                LocalDateTime derniereConnexion, Joueur joueur, Encadrant encadrant, Adherent adherent) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
        this.photo = photo;
        this.role = role;
        this.status = status;
        this.actif = actif;
        this.dateInscription = dateInscription;
        this.derniereConnexion = derniereConnexion;
        this.joueur = joueur;
        this.encadrant = encadrant;
        this.adherent = adherent;
    }
    
    // Builder pattern
    public static class UserBuilder {
        private Long id;
        private String email;
        private String password;
        private String nom;
        private String prenom;
        private String telephone;
        private String adresse;
        private String dateNaissance;
        private String photo;
        private Role role = Role.INSCRIT;
        private UserStatus status = UserStatus.PENDING;
        private Boolean actif = true;
        private LocalDateTime dateInscription = LocalDateTime.now();
        private LocalDateTime derniereConnexion;
        private Joueur joueur;
        private Encadrant encadrant;
        private Adherent adherent;
        
        public UserBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }
        
        public UserBuilder password(String password) {
            this.password = password;
            return this;
        }
        
        public UserBuilder nom(String nom) {
            this.nom = nom;
            return this;
        }
        
        public UserBuilder prenom(String prenom) {
            this.prenom = prenom;
            return this;
        }
        
        public UserBuilder telephone(String telephone) {
            this.telephone = telephone;
            return this;
        }
        
        public UserBuilder adresse(String adresse) {
            this.adresse = adresse;
            return this;
        }
        
        public UserBuilder dateNaissance(String dateNaissance) {
            this.dateNaissance = dateNaissance;
            return this;
        }
        
        public UserBuilder photo(String photo) {
            this.photo = photo;
            return this;
        }
        
        public UserBuilder role(Role role) {
            this.role = role;
            return this;
        }
        
        public UserBuilder status(UserStatus status) {
            this.status = status;
            return this;
        }
        
        public UserBuilder actif(Boolean actif) {
            this.actif = actif;
            return this;
        }
        
        public UserBuilder dateInscription(LocalDateTime dateInscription) {
            this.dateInscription = dateInscription;
            return this;
        }
        
        public UserBuilder derniereConnexion(LocalDateTime derniereConnexion) {
            this.derniereConnexion = derniereConnexion;
            return this;
        }
        
        public UserBuilder joueur(Joueur joueur) {
            this.joueur = joueur;
            return this;
        }
        
        public UserBuilder encadrant(Encadrant encadrant) {
            this.encadrant = encadrant;
            return this;
        }
        
        public UserBuilder adherent(Adherent adherent) {
            this.adherent = adherent;
            return this;
        }
        
        public User build() {
            return new User(id, email, password, nom, prenom, telephone, adresse, 
                           dateNaissance, photo, role, status, actif, dateInscription, derniereConnexion, joueur, encadrant, adherent);
        }
    }
    
    public static UserBuilder builder() {
        return new UserBuilder();
    }
}