package com.example.rdbms;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long stdId;
    private String coName;
    private Long coId;
    public Course(){

    }

    public Course(String coName){
        this.coName = coName;
    }
    public Long getCoId(){
        return coId;
    }
    public Long getStdId(){
        return stdId;
    }

    public String getCoName(){
        return coName;
    }
    public void setCoName(){
        this.coName = coName;
    }
}








