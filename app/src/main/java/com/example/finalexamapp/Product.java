package com.example.finalexamapp;

public class Product {
    public int id;
    public String name;
    public String productType;
    public int quantity;
    public double normalPrice;
    public int imageResId;
    public int discountPercent;
    public String discountDate;

    public Product(int id, String name, String productType, int quantity,
                   double normalPrice, int imageResId, int discountPercent, String discountDate) {
        this.id = id;
        this.name = name;
        this.productType = productType;
        this.quantity = quantity;
        this.normalPrice = normalPrice;
        this.imageResId = imageResId;
        this.discountPercent = discountPercent;
        this.discountDate = discountDate;
    }
}
