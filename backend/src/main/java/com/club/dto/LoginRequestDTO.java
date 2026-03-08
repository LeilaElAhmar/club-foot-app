package com.club.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;



public class LoginRequestDTO {

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String password;
    
    // Constructors
    public LoginRequestDTO() {}
    
    public LoginRequestDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    // Getters and Setters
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
    
    // Builder pattern
    public static class LoginRequestDTOBuilder {
        private String email;
        private String password;
        
        public LoginRequestDTOBuilder email(String email) {
            this.email = email;
            return this;
        }
        
        public LoginRequestDTOBuilder password(String password) {
            this.password = password;
            return this;
        }
        
        public LoginRequestDTO build() {
            return new LoginRequestDTO(email, password);
        }
    }
    
    public static LoginRequestDTOBuilder builder() {
        return new LoginRequestDTOBuilder();
    }
}
