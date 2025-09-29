package com.example.phimnganchill.model;

import com.example.phimnganchill.controller.Enum.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Users {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String username;
    String email;
    String password;
    String picture;
    @Enumerated(EnumType.STRING)
    Role role;
    LocalDateTime createdAt = LocalDateTime.now();

}
