package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;


@Entity
@Table(name = "flag_environment_state")
public class FlagEnvironmentState {
    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "organisation_id")
    private UUID organisation_id;

    @Column(name = "flag_id")
    private UUID flagId;

    @Column(name = "environment_id")
    private UUID environmentId;

    @Column(name = "enabled")
    private boolean enabled;

    public FlagEnvironmentState(){

    }
    public FlagEnvironmentState(UUID id, UUID organisation_id, UUID flagId, UUID environmentId, boolean enabled){
        this.id=id;
        this.organisation_id=organisation_id;
        this.flagId=flagId;
        this.environmentId=environmentId;
        this.enabled=enabled;
    }

    public UUID getId() {
        return id;
    }

    public UUID getOrganisation_id() {
        return organisation_id;
    }

    public UUID getFlagId() {
        return flagId;
    }

    public UUID getEnvironmentId() {
        return environmentId;
    }

    public boolean isEnabled() {
        return enabled;
    }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}

