package com.SIH.Train_Schedular.Models;

import jakarta.persistence.*;

@Entity
public class Roles {


    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Lob
    private String permissions;
}
