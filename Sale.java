/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

import java.time.LocalDateTime;

public class Sale {

    private int saleId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;
    private LocalDateTime saleDate;

    public Sale(int saleId, Customer customer,
            Product product, int quantity) {

        this.saleId = saleId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;

        this.totalAmount = product.getPrice() * quantity;

        this.saleDate = LocalDateTime.now();
    }
    // Constructor for loading sales from MySQL Database
public Sale(int saleId, Customer customer,
        Product product, int quantity,
        double totalAmount, LocalDateTime saleDate) {

    this.saleId = saleId;
    this.customer = customer;
    this.product = product;
    this.quantity = quantity;
    this.totalAmount = totalAmount;
    this.saleDate = saleDate;
}

    public int getSaleId() {
        return saleId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }
}