package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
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
@Check(constraints = "LENGTH(zipcode) = 5")
public class ZipCode {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Zipcode is required")
    @Column(columnDefinition = "varchar(5) not null unique")
    private String zipcode;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;

    @NotNull(message = "Charity id is required")
    private Integer charityId;
}
