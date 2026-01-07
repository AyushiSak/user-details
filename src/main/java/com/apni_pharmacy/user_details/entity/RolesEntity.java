package com.apni_pharmacy.user_details.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class RolesEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String authority;

}