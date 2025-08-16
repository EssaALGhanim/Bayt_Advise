package com.example.bayt.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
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
@Check(constraints = "LENGTH(national_id) = 10 and "+
                     "LENGTH(phone) = 10 and "+
                     "LENGTH(name) >= 3")
public class MosqueAdmin {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Size(min = 3, max = 60, message = "Name must be between 3 to 60 characters")
    @Column(columnDefinition = "varchar(60) not null")
    private String name;

    @NotEmpty(message = "Email is required")
    @Size(max = 255, message = "Email be 255 characters at most")
    @Email(message = "Email is not valid")
    @Column(columnDefinition = "varchar(255) not null unique")
    private String email;

    @NotEmpty(message = "Phone is required")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must be 10 digits and start with 05")
    @Column(columnDefinition = "varchar(10) not null")
    private String phone;

    @NotEmpty(message = "National ID is required")
    @Pattern(regexp = "^\\d{10}$", message = "National ID must be 10 digits")
    @Column(columnDefinition = "varchar(10) not null unique")
    private String national_id;


    @CreationTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(columnDefinition = "datetime not null")
    private LocalDateTime updated_at;
}
