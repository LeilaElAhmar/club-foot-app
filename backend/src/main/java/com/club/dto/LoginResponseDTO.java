package com.club.dto;

import com.club.model.User;

public class LoginResponseDTO {

    private String token;
    private String type = "Bearer";
    private UserInfoDTO user;

    // Constructors
    public LoginResponseDTO() {}
    
    public LoginResponseDTO(String token, String type, UserInfoDTO user) {
        this.token = token;
        this.type = type;
        this.user = user;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public UserInfoDTO getUser() {
        return user;
    }
    
    public void setUser(UserInfoDTO user) {
        this.user = user;
    }
    
    // Builder pattern
    public static class LoginResponseDTOBuilder {
        private String token;
        private String type = "Bearer";
        private UserInfoDTO user;
        
        public LoginResponseDTOBuilder token(String token) {
            this.token = token;
            return this;
        }
        
        public LoginResponseDTOBuilder type(String type) {
            this.type = type;
            return this;
        }
        
        public LoginResponseDTOBuilder user(UserInfoDTO user) {
            this.user = user;
            return this;
        }
        
        public LoginResponseDTO build() {
            return new LoginResponseDTO(token, type, user);
        }
    }
    
    public static LoginResponseDTOBuilder builder() {
        return new LoginResponseDTOBuilder();
    }
    
    // Nested UserInfoDTO class
    public static class UserInfoDTO {
        private Long id;
        private String email;
        private String nom;
        private String prenom;
        private User.Role role;
        private User.UserStatus status;
        private String photo;
        
        // Constructors
        public UserInfoDTO() {}
        
        public UserInfoDTO(Long id, String email, String nom, String prenom, 
                          User.Role role, User.UserStatus status, String photo) {
            this.id = id;
            this.email = email;
            this.nom = nom;
            this.prenom = prenom;
            this.role = role;
            this.status = status;
            this.photo = photo;
        }
        
        // Getters and Setters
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
        
        public User.Role getRole() {
            return role;
        }
        
        public void setRole(User.Role role) {
            this.role = role;
        }
        
        public User.UserStatus getStatus() {
            return status;
        }
        
        public void setStatus(User.UserStatus status) {
            this.status = status;
        }
        
        public String getPhoto() {
            return photo;
        }
        
        public void setPhoto(String photo) {
            this.photo = photo;
        }
        
        // Builder for UserInfoDTO
        public static class UserInfoDTOBuilder {
            private Long id;
            private String email;
            private String nom;
            private String prenom;
            private User.Role role;
            private User.UserStatus status;
            private String photo;
            
            public UserInfoDTOBuilder id(Long id) {
                this.id = id;
                return this;
            }
            
            public UserInfoDTOBuilder email(String email) {
                this.email = email;
                return this;
            }
            
            public UserInfoDTOBuilder nom(String nom) {
                this.nom = nom;
                return this;
            }
            
            public UserInfoDTOBuilder prenom(String prenom) {
                this.prenom = prenom;
                return this;
            }
            
            public UserInfoDTOBuilder role(User.Role role) {
                this.role = role;
                return this;
            }
            
            public UserInfoDTOBuilder status(User.UserStatus status) {
                this.status = status;
                return this;
            }
            
            public UserInfoDTOBuilder photo(String photo) {
                this.photo = photo;
                return this;
            }
            
            public UserInfoDTO build() {
                return new UserInfoDTO(id, email, nom, prenom, role, status, photo);
            }
        }
        
        public static UserInfoDTOBuilder builder() {
            return new UserInfoDTOBuilder();
        }
    }
}