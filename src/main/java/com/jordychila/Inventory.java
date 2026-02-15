package com.jordychila;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Ingredient> ingredients;

    public Inventory() {
        ingredients = new HashMap<>();
        loadInitialInventory();
    }

    private void loadInitialInventory() {

        ingredients.put("strawberry",
                new Ingredient("Strawberry", 5000, "g", 0.02));

        ingredients.put("banana",
                new Ingredient("Banana", 5000, "g", 0.015));

        ingredients.put("mango",
                new Ingredient("Mango", 5000, "g", 0.025));

        ingredients.put("ice",
                new Ingredient("Ice", 5000, "ml", 0.005));

        ingredients.put("condensedMilk",
                new Ingredient("Condensed Milk", 3000, "ml", 0.03));

        ingredients.put("sugar",
                new Ingredient("Sugar", 2000, "g", 0.01));
    }

    public void showInventory() {

        System.out.println("\n----------------- Current Inventory -----------------");

        for (Ingredient ingredient : ingredients.values()) {

            String left = String.format(
                    "%-30s",
                    ingredient.getName() + ": " +
                            ingredient.getQuantity() + " " +
                            ingredient.getUnit()
            );

            String right = String.format(
                    "Cost per %s: $%.3f",
                    ingredient.getUnit(),
                    ingredient.getCostPerUnit()
            );

            System.out.println(left + " | " + right);
        }

        System.out.println("-----------------------------------------------------\n");
    }


    public boolean hasEnough(String name, double requiredAmount) {
        Ingredient ingredient = ingredients.get(name);
        return ingredient != null && ingredient.hasEnough(requiredAmount);
    }

    public void reduceIngredient(String name, double amount) {
        Ingredient ingredient = ingredients.get(name);
        if (ingredient != null) {
            ingredient.reduceQuantity(amount);
        }
    }

    public Ingredient getIngredient(String name) {
        return ingredients.get(name);
    }
}