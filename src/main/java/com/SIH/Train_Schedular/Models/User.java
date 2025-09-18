package com.SIH.Train_Schedular.Models;

import jakarta.persistence.*;

@Entity
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String image;

    @Column(unique=true)
    private String email;

    private Long emailVerificationTime;
    private boolean isAnonymous;

    private String role;


}
