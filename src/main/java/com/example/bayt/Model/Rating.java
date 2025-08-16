package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "value >= 0 and value <= 5")
public class Rating {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Value is required")
    @Min(value = 0, message = "Rating must be between 0 and 5")
    @Max(value = 5, message = "Rating must be between 0 and 5")
    @Column(columnDefinition = "int not null")
    private Integer value;

    @Size(max = 300, message = "Comment must be 300 characters at most")
    @Column(columnDefinition = "varchar(300) not null")
    private String comment;

    @NotNull(message = "Ticket id is required")
    @Column(columnDefinition = "int not null unique")
    private Integer ticketId;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;


}
