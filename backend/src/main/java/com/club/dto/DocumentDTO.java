package com.club.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import com.club.model.Document;
import com.club.model.User;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentDTO {
    private Long id;
    private String nom;
    private String type;
    private String url;
    private LocalDate dateExpiration;
    private boolean valide;
    private Long userId;
    private String userNom;
    private String userPrenom;
    private LocalDateTime uploadDate;
    private String uploadedBy;
    private long joursRestants;

    public static DocumentDTO fromEntity(Document document) {
        long jours = 0;
        if (document.getDateExpiration() != null) {
            jours = ChronoUnit.DAYS.between(LocalDate.now(), document.getDateExpiration());
        }

        DocumentDTO dto = new DocumentDTO();
        dto.setId(document.getId());
        dto.setNom(document.getNom());
        dto.setType(document.getType().name());
        dto.setUrl(document.getUrl());
        dto.setDateExpiration(document.getDateExpiration());
        dto.setValide(document.isValide());
        dto.setUserId(document.getUser().getId());
        dto.setUserNom(document.getUser().getNom());
        dto.setUserPrenom(document.getUser().getPrenom());
        dto.setUploadDate(document.getUploadDate());
        dto.setUploadedBy(document.getUploadedBy());
        dto.setJoursRestants(jours);
        return dto;
    }
}
