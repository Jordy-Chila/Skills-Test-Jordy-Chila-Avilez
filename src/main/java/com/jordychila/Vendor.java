package com.jordychila;

import java.util.ArrayList;
import java.util.List;

public class Vendor {

    private Inventory inventory;
    private List<Sale> sales = new ArrayList<>();

    public Vendor(Inventory inventory) {
        this.inventory = inventory;
    }

    public void sellDrink(List<String> flavors, Size size) {

        Drink drink = new Drink(flavors, size);

        double ice = drink.requiredIce();
        double milk = drink.requiredMilk();
        double sugar = drink.requiredSugar();

        // Validate fruits
        for (String flavor : flavors) {
            double grams = drink.convertToGrams(flavor);
            if (!inventory.hasEnough(flavor, grams)) {
                System.out.println("Not enough " + flavor);
                return;
            }
        }

        // Validate base ingredients
        if (!inventory.hasEnough("ice", ice) ||
                !inventory.hasEnough("condensedMilk", milk) ||
                !inventory.hasEnough("sugar", sugar)) {

            System.out.println("Not enough base ingredients.");
            return;
        }

        // Reduce inventory
        for (String flavor : flavors) {
            inventory.reduceIngredient(flavor,
                    drink.convertToGrams(flavor));
        }

        inventory.reduceIngredient("ice", ice);
        inventory.reduceIngredient("condensedMilk", milk);
        inventory.reduceIngredient("sugar", sugar);

        // Financials
        double price = calculatePrice(size);
        double cost = calculateDrinkCost(drink);
        double profit = price - cost;

        sales.add(new Sale(flavors, size, price));

        System.out.println("\nDrink sold!");
        System.out.println("Price: $" + price);
        System.out.println("Cost: $" + String.format("%.2f", cost));
        System.out.println("Profit: $" + String.format("%.2f", profit));

        checkLowInventory(drink);
    }

    private double calculatePrice(Size size) {
        switch (size) {
            case SMALL: return 3.0;
            case MEDIUM: return 4.5;
            case LARGE: return 6.0;
            default: return 4.5;
        }
    }

    private double calculateDrinkCost(Drink drink) {

        double totalCost = 0;

        for (String flavor : drink.getFlavors()) {
            double grams = drink.convertToGrams(flavor);
            totalCost += inventory
                    .getIngredient(flavor)
                    .calculateCost(grams);
        }

        totalCost += inventory.getIngredient("ice")
                .calculateCost(drink.requiredIce());

        totalCost += inventory.getIngredient("condensedMilk")
                .calculateCost(drink.requiredMilk());

        totalCost += inventory.getIngredient("sugar")
                .calculateCost(drink.requiredSugar());

        return totalCost;
    }

    private void checkLowInventory(Drink drink) {

        System.out.println("\n--- Inventory Warnings ---");

        boolean warning = false;

        for (String flavor : drink.getFlavors()) {
            double needed = drink.convertToGrams(flavor) * 4;

            if (!inventory.hasEnough(flavor, needed)) {
                System.out.println("Low inventory: " + flavor);
                warning = true;
            }
        }

        if (!inventory.hasEnough("ice",
                drink.requiredIce() * 4)) {
            System.out.println("Low inventory: ice");
            warning = true;
        }

        if (!inventory.hasEnough("condensedMilk",
                drink.requiredMilk() * 4)) {
            System.out.println("Low inventory: condensed milk");
            warning = true;
        }

        if (!inventory.hasEnough("sugar",
                drink.requiredSugar() * 4)) {
            System.out.println("Low inventory: sugar");
            warning = true;
        }

        if (!warning) {
            System.out.println("Inventory levels OK");
        }

        System.out.println("---------------------------\n");
    }

    public void printDailyReport() {

        double total = 0;

        System.out.println("\n--- Daily Sales Report ---");

        for (Sale sale : sales) {
            System.out.println(sale);
            total += sale.getPrice();
        }

        System.out.println("\nTotal Revenue: $" + total);
        System.out.println("---------------------------\n");
    }
}