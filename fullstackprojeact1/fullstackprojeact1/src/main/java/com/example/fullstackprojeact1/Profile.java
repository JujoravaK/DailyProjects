package com.example.fullstackprojeact1;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="profiles")
@Data
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "email",nullable = false,unique = true)
    private String email;
    @Column(name = "phone no")
    private String phone;


}
