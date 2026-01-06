package com.digitalwork.aadharcrm.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "sub_users")
public class SubUser  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Retailer (Foreign key)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "retailer_id")
    @JsonIgnore
    private User retailer;

    // CHILD / SENIOR / MOBILE
    @Column(name = "user_type")
    private String userType;

    // Who applied (usually retailer)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "applied_by")
    @JsonIgnore
    private User appliedBy;

    // Common fields
    private String name;
    private String fatherName;
    private String dob;
    private String email;
    private String mobileNo;
    private String aadhaarNo;
    private String address;
    private String gender;

    // Child-specific
    private String parentAadhaar;
    private String selectedParent;
    private String parentName;

    // Status
    @Column(name = "status")
    private String status = "IN_PROGRESS";

    private String ackUrl;
    private String slipUrl;

    // Admin / BackOffice remarks
    @Column(columnDefinition = "TEXT")
    private String remarks;

    // JSON fields
    @Column(columnDefinition = "JSON")
    private String proofs;

    @Column(columnDefinition = "JSON")
    private String fingerprints;

    @Column(name = "created_on")
    private LocalDateTime createdOn = LocalDateTime.now();
}

