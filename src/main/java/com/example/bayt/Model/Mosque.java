package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Check(constraints = "LENGTH(registration_number) = 10 and " +
                     "LENGTH(name) >= 5 and "+
                     "LENGTH(zipcode) = 5")
public class Mosque {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Size(min = 5, max = 255, message = "Name must be between 5 to 255 characters")
    @Column(columnDefinition = "varchar(255) not null")
    private String name;

    @NotEmpty(message = "Registration Number is required")
    @Size(min = 10, max = 10, message = "Registration Number must be 10 characters")
    @Column(columnDefinition = "varchar(10) not null unique")
    private String  registration_number;

    @NotEmpty(message = "Zipcode is required")
    @Column(columnDefinition = "varchar(5) not null")
    private String zipcode;

    @NotNull(message = "Mosque Admin id is required")
    @Column(columnDefinition = "int not null")
    private Integer adminId;

    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;

}
