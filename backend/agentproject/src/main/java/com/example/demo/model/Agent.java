package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.HashSet;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Agent {

    @Id
    private String userId; 

    private String username;
    private String fullName;
    private String gender;
    private String email;
    private String emailPec;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Role> roles = new HashSet<>();

    private LocalDate dateOfBirth;
    private LocalDateTime lastLogin;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private Boolean active;

    @OneToOne(cascade = CascadeType.ALL)
    private UserInfo userInfo;

    @OneToOne(cascade = CascadeType.ALL)
    private UserAddress userAddress;
}