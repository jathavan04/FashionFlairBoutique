/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

public class Product {
    @Override
public String toString() {
    return productId + " - " + itemName + " - Rs. " + price;
}

    private int productId;
    private String itemName;
    private String brand;
    private String category;
    private String size;
    private String color;
    private double price;

    public Product(int productId, String itemName, String brand,
            String category, String size, String color, double price) {

        this.productId = productId;
        this.itemName = itemName;
        this.brand = brand;
        this.category = category;
        this.size = size;
        this.color = color;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getItemName() {
        return itemName;
    }

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    
}
