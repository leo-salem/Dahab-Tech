package com.saloom.task.model;

public class Review {
    private int id;
    private int productId;
    private String username;
    private String comment;
    private String createdAt;

    public Review() {}

    public Review(int id, int productId, String username, String comment, String createdAt) {
        this.id = id;
        this.productId = productId;
        this.username = username;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
