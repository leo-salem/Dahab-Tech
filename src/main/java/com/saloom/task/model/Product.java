package com.saloom.task.model;

public class Product {
    private int id;
    private String item;
    private float price;
    private String description;

    public Product() {}

    public Product(int id, String item, float price, String description) {
        this.id = id;
        this.item = item;
        this.price = price;
        this.description = description;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
