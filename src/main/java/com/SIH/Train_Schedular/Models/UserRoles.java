package com.SIH.Train_Schedular.Models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserRoles {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long userId;


}
