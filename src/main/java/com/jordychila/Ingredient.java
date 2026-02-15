package com.jordychila;

public class Ingredient {

    private String name;
    private double quantity;
    private String unit;
    private double costPerUnit;

    public Ingredient(String name, double quantity, String unit, double costPerUnit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.costPerUnit = costPerUnit;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public double getCostPerUnit() {
        return costPerUnit;
    }

    public void reduceQuantity(double amount) {
        this.quantity -= amount;
    }

    public boolean hasEnough(double requiredAmount) {
        return this.quantity >= requiredAmount;
    }

    public double calculateCost(double amount) {
        return amount * costPerUnit;
    }

    @Override
    public String toString() {
        return name + ": " + quantity + " " + unit +
                " | Cost per " + unit + ": $" + costPerUnit;
    }
}