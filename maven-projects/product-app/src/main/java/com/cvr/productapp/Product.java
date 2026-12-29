package com.cvr.productapp;

public class Product {
    int pid;
    String name;
    double price;

    public Product(int pid,String name,double price) {
        this.pid=pid;
        this.name=name;
        this.price=price;
    }

    public int getId() {
        return pid;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setId(int pid) {
        this.pid = pid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString(){
        return pid+" "+name+" "+price;
    }
    
}
