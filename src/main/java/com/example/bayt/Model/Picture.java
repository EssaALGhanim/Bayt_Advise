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

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "LOWER(posted_by) IN ('mosque_admin', 'maintenance_team') and " +
                     "LOWER(posted_by) IN ('jpg', 'jpeg','png')")
public class Picture {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "format is required")
    @Pattern(regexp = "^(?i)(jpg|jpeg|png)$", message = "format must be one of: jpg, jpeg, png")
    @Column(columnDefinition = "varchar(4) not null")
    private String format;

    @NotNull(message = "Posted By is required")
    @Pattern(regexp = "^(?i)(mosque_admin|maintenance_team)$")
    @Column(columnDefinition = "varchar(15) not null")
    private String posted_by;


    @NotEmpty(message = "URL is required")
    @Column(columnDefinition = "varchar(255) not null")
    private String url;

    @NotNull(message = "Ticket id is required")
    @Column(columnDefinition = "int not null")
    private Integer ticketId;

    @CreationTimestamp
    private Integer created_at;


}
