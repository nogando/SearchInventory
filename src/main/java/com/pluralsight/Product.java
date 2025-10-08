package com.pluralsight;

public class Product {

    //Class Variables
    private int id;
    private String productName;
    private double productPrice;





    //Constructors
    public Product(int id, String productName, double productPrice) {
        this.id = id;
        this.productName = productName;
        this.productPrice = productPrice;
    }





    // getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }





    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }









    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }
}

