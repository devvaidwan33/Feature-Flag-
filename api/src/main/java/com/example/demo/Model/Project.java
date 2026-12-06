package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name="project")
public class Project {
    @Id
    @Column(name="id")
    private UUID id;
    @Column(name="organisation_id")
    private UUID organisationId;
    @Column(name="name")
    private String name;

    public Project(){

    }

     public Project (UUID id, UUID organisationId, String name){
         this.id=id;
         this.organisationId=organisationId;
         this.name=name;
     }

    public UUID getId() {
        return id;
    }

    public UUID getOrganisationId() {
        return organisationId;
    }

    public String getName() {
        return name;
    }
}
