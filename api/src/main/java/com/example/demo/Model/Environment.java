package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;


@Entity
@Table(name = "environment")
public class Environment {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "organisation_id")
    private UUID organisationId;

    @Column(name = "project_id")
    private UUID projectId;

    @Column(name = "key")
    private String key;

    public Environment(){

    }
    public Environment (UUID id, UUID organisationId,UUID projectId, String key){
        this.id=id;
        this.organisationId=organisationId;
        this.projectId=projectId;
        this.key=key;
    }

    public UUID getId() {
        return id;
    }

    public UUID getOrganisationId() {
        return organisationId;
    }

    public UUID getProjectId() {
        return projectId;
    }

    public String getKey() {
        return key;
    }
}
