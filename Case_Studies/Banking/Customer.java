package com.banking.customer;
public class Customer {
    private static int id=1000;
    private String customerId;
    private String name;
    private String email;
    private String phone;
    public Customer(){
        this.customerId="CU_"+(++id);
        this.name="";
        this.email="xyz@gmail.com";
        this.phone="1234567890";
    }
    public Customer(String name,String email,String phone){
        this.customerId="CU_"+(++id);
        this.name=name;
        this.email=email;
        this.phone=phone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getCustomerId() {
        return customerId;
    }
    public String getEmail() {
        return email;
    }
    public String getName() {
        return name;
    }
    public String getPhone() {
        return phone;
    }
    @Override
    public String toString() {
        return this.customerId+" Name: "+this.name+" Email: "+this.email+" Phone: "+this.phone;
    }
}