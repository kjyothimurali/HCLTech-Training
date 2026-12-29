package com.ecommerce.product;
public abstract class Product implements Comparable<Product> {
    private int pid=100;
    private String productId;
    private String name;
    private double price;
    private int stock;
    // TODO: Create constructor using this.
    public Product(){
        this.productId="PR_"+(++pid);
        this.name="";
        this.price=-1;
        this.stock=0;
    }
    public Product(String name,double price,int stock){
        this.productId="PR_"+(++pid);
        this.name=name;
        this.price=price;
        this.stock=stock;
    }
    // TODO: Generate getters; control stock updates.
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public String getProductId() {
        return productId;
    }
    public int getStock() {
        return stock;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    // TODO: Declare abstract calculateDiscount().
    @Override 
    public abstract double calculateDiscount();
    // TODO: Implement compareTo() to sort by product ID.
    @Override 
    public int compareTo(Product other){
        return this.productId.compareTo(other.productId);
    }
    // TODO: Add reduceStock(quantity) with validation.
    public void reduceStock(int quantity){
        if(stock<quantity){
            throw new OutOfStockException("")
        }
    }
    // TODO: Override toString().
}