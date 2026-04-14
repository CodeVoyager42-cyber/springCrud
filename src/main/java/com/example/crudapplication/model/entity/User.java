package com.example.crudapplication.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name = "user_id")
    private Long id;

    @Column(nullable = false, length = 100, name = "user_name")
    private String name;

    @Column(nullable = false, unique = true, length = 100, name = "user_email")
    private String email;

    @CreationTimestamp
    @Column(name = "User_Created_At")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "User_Updated_At")
    private LocalDateTime updatedAt;


    @EqualsAndHashCode.Include
    @ToString.Include
    public Long getId() { return id; }
}