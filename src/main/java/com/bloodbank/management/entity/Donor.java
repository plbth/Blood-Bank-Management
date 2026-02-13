package com.bloodbank.management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "donors")
@Data
public class Donor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "donor_id")
    private Long donorId;

    @Column(nullable = false)
    private String name;

    @Column(name = "dob")
    private LocalDate dob;

    private String gender;

    @Column(name = "contact_number")
    private String contactNumber;

    private String email;

    private String address;

    @Column(name = "number_of_donations")
    private Integer numberOfDonations;

    @Column(name = "blood_type")
    private String bloodType;
}
