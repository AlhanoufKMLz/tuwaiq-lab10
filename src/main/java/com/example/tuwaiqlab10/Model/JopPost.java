package com.example.tuwaiqlab10.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JopPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Title must not be empty")
    @Size(min = 5, message = "Title must be more than 4 characters")
    private String title;

    @Column(columnDefinition = "varchar(500) not null")
    @NotEmpty(message = "Description must not be empty")
    private String description;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Location must not be empty")
    private String location;

    @Column(columnDefinition = "int not null check (salary > 0)")
    @NotNull(message = "Salary must not be null")
    @Positive(message = "Salary must be positive number")
    private Double salary;

    @Column(columnDefinition = "datetime default CURRENT_TIMESTAMP", insertable = false)
    private LocalDateTime postingDate;
}
