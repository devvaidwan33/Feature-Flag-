package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name="flag")
public class Flag {
    @Id
    @Column(name = "id")
    private UUID id;
    @Column(name="organisation_id")
    private UUID organizationId;
    @Column(name="project_id")
    private UUID projectId;
    @Column(name="key")
    private String key;
    @Column(name = "name")
    private String name;
    @Column(name="description")
    private String description;


    public Flag(){

    }

    public Flag(UUID id, UUID organizationId, UUID projectId, String key, String name, String description) {
        this.id = id;
        this.organizationId = organizationId;
        this.projectId = projectId;
        this.key = key;
        this.name = name;
        this.description = description;

    }

    public Flag(UUID id, UUID organizationId, UUID projectId, String key, String name) {
        this(id, organizationId, projectId, key, name, null);
    }

    public UUID getId() { return id; }
    public UUID getOrganizationId() { return organizationId; }
    public UUID getProjectId() { return projectId; }
    public String getKey() { return key; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    public void setDescription(String description) {
        this.description = description;
    }
}
