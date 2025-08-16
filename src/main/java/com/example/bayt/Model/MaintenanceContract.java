package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MaintenanceContract {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "datetime not null")
    private LocalDateTime start_date;

    @Column(columnDefinition = "datetime not null")
    private LocalDateTime end_date;

    @PositiveOrZero(message = "costs must be a positive or zero number")
    @Column(columnDefinition = "double not null")
    private Double costs;

    @NotNull(message = "Ticket id is required")
    @Column(columnDefinition = "int not null")
    private Integer ticketId;

    @NotNull(message = "Maintenance team id is required")
    @Column(columnDefinition = "int not null")
    private Integer maintenanceTeamId;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;
}
