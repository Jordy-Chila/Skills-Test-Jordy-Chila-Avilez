package com.jordychila;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Sale {

    private List<String> flavors;
    private Size size;
    private double price;
    private LocalDateTime date;

    public Sale(List<String> flavors, Size size, double price) {
        this.flavors = flavors;
        this.size = size;
        this.price = price;
        this.date = LocalDateTime.now();
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy 'H:'HH:mm:ss");

        return date.format(formatter)
                + " - "
                + size
                + " - "
                + flavors
                + " - $"
                + String.format("%.2f", price)
                + " USD";
    }
}
