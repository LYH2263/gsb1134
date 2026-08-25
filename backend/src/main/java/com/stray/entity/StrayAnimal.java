package com.stray.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "stray_animals")
public class StrayAnimal {

    public static final String STATUS_AVAILABLE = "available";
    public static final String STATUS_ADOPTED = "adopted";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(nullable = false, length = 50)
    private String species;
    
    private Integer age;
    
    @Column(length = 10)
    private String gender;
    
    @Column(length = 50)
    private String color;
    
    @Column(name = "health_status", length = 100)
    private String healthStatus;
    
    @Column(length = 200)
    private String location;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "adoption_status", nullable = false, length = 20)
    private String adoptionStatus = STATUS_AVAILABLE;
}
