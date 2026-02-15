package com.jordychila;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();
        Vendor vendor = new Vendor(inventory);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n============ Fruit Drink Inventory System ============");
            System.out.println("1. Show Inventory");
            System.out.println("2. Sell Drink");
            System.out.println("3. Show Daily Report");
            System.out.println("4. Exit");
            System.out.println("======================================================");
            System.out.print("Select an option: ");

            String input = scanner.nextLine();
            int option;

            try {
                option = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }

            switch (option) {

                case 1:
                    inventory.showInventory();
                    break;

                case 2:
                    Size size = selectSize(scanner);
                    if (size == null) {
                        System.out.println("Returning to main menu.");
                        break;
                    }

                    List<String> flavors = selectFlavors(scanner);
                    if (flavors == null || flavors.isEmpty()) {
                        System.out.println("No flavors selected. Returning to main menu.");
                        break;
                    }

                    vendor.sellDrink(flavors, size);
                    break;

                case 3:
                    vendor.printDailyReport();
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private static Size selectSize(Scanner scanner) {

        while (true) {
            System.out.println("\n\n------------------------------------------------------");
            System.out.println("Select Size:");
            System.out.println("------------------------------------------------------");
            System.out.println("1. Small (200ml)");
            System.out.println("2. Medium (300ml)");
            System.out.println("3. Large (400ml)");

            System.out.println("\n0. Cancel");
            System.out.print("\nOption: ");

            String input = scanner.nextLine();

            switch (input) {
                case "0":
                    return null; // usuario cancela
                case "1":
                    return Size.SMALL;
                case "2":
                    return Size.MEDIUM;
                case "3":
                    return Size.LARGE;
                default:
                    System.out.println("Invalid size selection. Enter 1, 2, 3 or 0 to cancel.");
            }
        }
    }

    private static List<String> selectFlavors(Scanner scanner) {

        while (true) {
            List<String> flavors = new ArrayList<>();

            System.out.println("\n\n------------------------------------------------------");
            System.out.println("Available Flavors:");
            System.out.println("------------------------------------------------------");
            System.out.println("1. Strawberry");
            System.out.println("2. Banana");
            System.out.println("3. Mango");

            System.out.println("\n0. Cancel");
            System.out.println("\n* You can choose up to 2 flavors (e.g., 1 2)\n");

            System.out.print("Enter flavor numbers separated by space: ");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                return null; // usuario cancela
            }

            String[] selections = input.split("\\s+");

            for (String selection : selections) {
                switch (selection) {
                    case "1":
                        if (!flavors.contains("strawberry")) flavors.add("strawberry");
                        break;
                    case "2":
                        if (!flavors.contains("banana")) flavors.add("banana");
                        break;
                    case "3":
                        if (!flavors.contains("mango")) flavors.add("mango");
                        break;
                    default:
                        System.out.println("Invalid flavor option: " + selection);
                }
            }

            if (flavors.size() > 2) {
                System.out.println("Maximum 2 flavors allowed. Try again.");
                continue; // vuelve a pedir
            }

            return flavors;
        }
    }
}
