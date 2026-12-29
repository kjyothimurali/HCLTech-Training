package com.cvr;

public class Student {
    private static int i=1000;
    private String id;
    private String name;
    private Department dept;
    public Student(String name,String d){
        this.id="St_"+(++i);
        this.name=name;
        switch(d){
            case "CSE":this.dept=new Department("CSE","Ravi");
            break;
            case "ECE":this.dept=new Department("ECE","Suma");
            break;
            default :this.dept=new Department("Department","Head of Dept");
        }

    }
    
    @Override
    public String toString(){
        return "Student Id: "+id+" Name: "+name+" Department: "+dept;
    }
}
