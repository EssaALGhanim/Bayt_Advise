package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints =  "LENGTH(discerption) >= 10 and "+
                     "urgency_level >= 1 and urgency_level <= 5 and "+
        "LOWER(type_of_service) IN ('electrical', 'plumbing', 'cleaning', 'hvac', 'sound_system', 'lighting', 'carpentry', 'painting', 'security', 'supplies', 'other') and "+
        "LOWER(status) IN ('pending', 'in_progress', 'resolved', 'cancelled')")
public class Ticket {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @Pattern(regexp = "^(?i)(pending|in_progress|resolved|cancelled)$", message = "Status must be one of: PENDING, IN_PROGRESS, RESOLVED, or CANCELLED")
    @Column(columnDefinition = "varchar(11) not null")
    private String status;



    @Column(columnDefinition = "int not null")
    private Integer urgency_level;

    @NotEmpty(message = "Discerption is required")
    @Size(min = 10, max = 300, message = "Discerption must be between 10 and 300 characters")
    @Column(columnDefinition = "varchar(300) not null")
    private String discerption;

    @NotEmpty(message = "Type of Service is required")
    @Pattern(regexp = "^(?i)(ELECTRICAL|PLUMBING|CLEANING|HVAC|SOUND_SYSTEM|LIGHTING|CARPENTRY|PAINTING|SECURITY|SUPPLIES|OTHER)$", message = "Category must be one of: ELECTRICAL, PLUMBING, CLEANING, HVAC, SOUND_SYSTEM, LIGHTING, CARPENTRY, PAINTING, SECURITY, SUPPLIES, or OTHER")
    private String type_of_service;

    @NotNull(message = "Charity id is required")
    @Column(columnDefinition = "int not null")
    private Integer mosqueId;


    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;
}
