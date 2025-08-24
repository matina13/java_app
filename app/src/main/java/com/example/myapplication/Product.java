package com.example.myapplication;

public class Product {
    private String productId;
    private String title;
    private String description;
    private String releaseDate;
    private double price;
    private String location;

    public Product(String productId, String title, String description, String releaseDate, double price, String location) {
        this.productId = productId;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.price = price;
        this.location = location;
    }

    // Add getters if needed
    public String getProductId() { return productId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getReleaseDate() { return releaseDate; }
    public double getPrice() { return price; }
    public String getLocation() { return location; }
}
