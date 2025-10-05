package com.cibertec.users.msvc_users.models;

// src/main/java/com/cibertec/users/models/User.java

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data // Anotación de Lombok para generar getters, setters, toString, etc.
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Campo id (Long) [cite: 25]

    private String dni; // Campo dni (String) [cite: 26]
    private String nombres; // Campo nombres (String) [cite: 27]
    private String apellidos; // Campo apellidos (String) [cite: 28]

    @Temporal(TemporalType.DATE)
    private Date nacimiento; // Campo nacimiento (Date) [cite: 29]
    private String port;
}