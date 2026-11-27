/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fashionflairboutique;

public class Discount {

    private int discountId;
    private String discountName;
    private double discountPercentage;

    public Discount(int discountId, String discountName,
                    double discountPercentage) {

        this.discountId = discountId;
        this.discountName = discountName;
        this.discountPercentage = discountPercentage;
    }

    public int getDiscountId() {
        return discountId;
    }

    public String getDiscountName() {
        return discountName;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public double calculateDiscount(double price) {

        return price * discountPercentage / 100;
    }

    public double calculateFinalPrice(double price) {

        return price - calculateDiscount(price);
    }

    @Override
    public String toString() {
        return discountName + " - " + discountPercentage + "%";
    }
}
