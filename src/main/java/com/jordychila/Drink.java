package com.jordychila;

import java.util.List;

public class Drink {

    private List<String> flavors;
    private Size size;

    public Drink(List<String> flavors, Size size) {
        this.flavors = flavors;
        this.size = size;
    }

    public List<String> getFlavors() {
        return flavors;
    }

    public Size getSize() {
        return size;
    }

    private static final double FRUIT_PER_100ML = 50;
    private static final double ICE_PER_100ML = 30;
    private static final double MILK_PER_100ML = 20;
    private static final double SUGAR_PER_100ML = 8;

    private double multiplier() {
        return size.getMl() / 100.0;
    }

    public double requiredIce() {
        return ICE_PER_100ML * multiplier();
    }

    public double requiredMilk() {
        return MILK_PER_100ML * multiplier();
    }

    public double requiredSugar() {
        return SUGAR_PER_100ML * multiplier();
    }

    public double requiredFruitPerFlavor() {
        return (FRUIT_PER_100ML * multiplier()) / flavors.size();
    }

    public double convertToGrams(String flavor) {
        double fruitMl = requiredFruitPerFlavor();

        switch (flavor.toLowerCase()) {
            case "strawberry":
                return fruitMl * 1.0;
            case "banana":
                return fruitMl * 1.2;
            case "mango":
                return fruitMl * 1.4;
            default:
                throw new IllegalArgumentException("Invalid flavor");
        }
    }
}
