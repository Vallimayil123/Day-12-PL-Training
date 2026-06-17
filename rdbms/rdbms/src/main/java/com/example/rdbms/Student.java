package com.example.rdbms;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long stdId;
    private String stdName;
    private Long cId;
    public Student(){

    }

    public Student(String stdName){
        this.stdName = stdName;
    }
    public Long getStdId(){
        return stdId;
    }
    public Long getcId(){
        return cId;
    }
    public String getStdName(){
        return stdName;
    }
    public void setStdName(){
        this.stdName = stdName;
    }
}
