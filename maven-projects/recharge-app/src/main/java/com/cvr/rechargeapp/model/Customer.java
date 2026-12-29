package com.cvr.rechargeapp.model;
public class Customer{
    private String name;
    private String number;
    public Customer(){

    }
    public Customer(String name,String number){
        this.name=name;
        setNumber(number);
    }
    public String getName() {
        return name;
    }public void setName(String name) {
        this.name = name;
    }public String getNumber() {
        return number;
    }public void setNumber(String number) {
        if(number!=null && number.matches("\\d{10}")){
            this.number=number;
        }
        else{
            throw new IllegalArgumentException("Invalid phone number, must be 10 digit");

        }
    }
}