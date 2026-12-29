package com.cvr.model;

public class Student {
    private int id;
    private String name;
    private int did;
    public Student(int id,String name){
        this.id=id;
        this.name=name;
        this.did=did;
    }
    @Override
    public String toString() {
        return id+" "+name+" "+did;
        
    }
}
