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
public class User {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "Name must not be empty")
    @Size(min = 5, message = "Name must be at least 5 character")
    @Pattern(regexp = "^[a-zA-Z]*$", message = "Only letters are allowed")
    private String name;

    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "E-mail must not be empty")
    @Email(message = "Invalid E-mail")
    private String email;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Password must not be empty")
    private String password;

    @Column(columnDefinition = "int check (age > 21)")
    @NotNull(message = "Age must not be null")
    @Min(value = 22, message = "age must be more than 21")
    private Integer age;

    @Column(columnDefinition = "varchar(20) not null check (role = 'JOP_SEEKER' or role = 'EMPLOYER')")
    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "(?i)^(JOP_SEEKER|EMPLOYER)$", message = "Role must be either JOP_SEEKER or EMPLOYER only")
    private String role;
}
