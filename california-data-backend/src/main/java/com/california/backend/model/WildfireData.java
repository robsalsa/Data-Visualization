package com.california.backend.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cali_wildfire_data")
public class WildfireData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Database

    private String incidentId; // Identifier
    private String incidentName; // Name
    private LocalDateTime incidentDateLastUpdate; // Updated
    private LocalDateTime incidentDateCreated; // Created
    private String incidentAdministrativeUnit; // Unit
    private String incidentCountry; // Country
    private String incidentLocation; // Location
    private Double incidentAcresBurned; // Acres
    private Integer incidentContainment; // Containment
    private Integer incidentControl; // Control
    private String incidentCooperatingAgencies; // Agencies
    private String incidentUrl; // URL
    private LocalDate incidentDateExtinguished; // Extinguished
    private Boolean isActive; // Active
    private Double incidentLongitude; // Longitude
    private Double incidentLatitude; // Latitude
}
