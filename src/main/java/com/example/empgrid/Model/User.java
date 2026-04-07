package com.example.empgrid.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {

    @Id
    private String uid;
    private String uname;


}
