package com.example.clothingstore;

public class Product {
    private final String name;
    private final String category;
    private final int price;
    private final String description;

    public Product(String name, String category, int price, String description) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getPrice() { return price; }
    public String getDescription() { return description; }
}
