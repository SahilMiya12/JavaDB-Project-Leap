package com.example.kickoff.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private int duration;
    private String instructor;
    private int credits; // Add this field to match database
   
    public Course(){}
    
    public Course(String name, String description, int duration, String instructor, int credits){
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.instructor = instructor;
        this.credits = credits;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
   
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }       
    public void setDescription(String description){
        this.description = description;
    }

    public int getDuration(){
        return duration;
    }
    public void setDuration(int duration){
        this.duration = duration;
    }

    public String getInstructor(){
        return instructor;
    }
    public void setInstructor(String instructor){
        this.instructor = instructor;
    }

    public int getCredits(){
        return credits;
    }
    public void setCredits(int credits){
        this.credits = credits;
    }
}