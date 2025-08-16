package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
@Check(constraints = "LOWER(specialization) IN ('electrical', 'plumbing', 'cleaning', 'hvac', 'sound_system', 'lighting', 'carpentry', 'painting', 'security','delivery')")
public class MaintenanceTeam {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Pattern(regexp = "^(?i)(ELECTRICAL|PLUMBING|CLEANING|HVAC|SOUND_SYSTEM|LIGHTING|CARPENTRY|PAINTING|SECURITY|DELIVERY)$", message = "Category must be one of: ELECTRICAL, PLUMBING, CLEANING, HVAC, SOUND_SYSTEM, LIGHTING, CARPENTRY, PAINTING, SECURITY, DELIVERY")
    @Column(columnDefinition = "varchar(15) not null")
    private String specialization;

    @NotNull(message = "Charity id is required")
    @Column(columnDefinition = "int not null")
    private Integer charityId;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;
}
