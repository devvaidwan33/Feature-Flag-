package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name ="Organisation")
public class Organisation {
    @Id
    @Column(name="id")
    private UUID id;
    @Column(name="name")
    private String name;

    public Organisation(){

    }
     public Organisation(UUID id, String name){
        this.id=id;
        this.name=name;
    }
    public UUID getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}
