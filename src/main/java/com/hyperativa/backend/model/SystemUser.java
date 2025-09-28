package com.hyperativa.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class SystemUser {
    @Id
    private String id;
    private String username;
    private String password;

    public SystemUser(){
        this.id = java.util.UUID.randomUUID().toString();
    }
}
