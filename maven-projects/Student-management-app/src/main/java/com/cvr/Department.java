package com.cvr;

public class Department {
    private static int id=1000;
    private String did;
    private String dname;
    private String hod;
    public Department(String dname,String hod){
        this.did="Dp_"+(++id);
        this.dname=dname;
        this.hod=hod;
    }
    @Override
    public String toString(){
        return " Department Id: "+did+" Dept Name: "+dname+" HOD: "+hod;
    }
}

