package com.safedjio.webtask.entity;
import java.math.BigDecimal;

public class Item extends AbstractEntity {
    private String title;
    private String author;
    private BigDecimal price;
    private int quantity;
    private String description;
    private String genre;

    public Item() {}
    public Item(int id, String title, String author, BigDecimal price,
                int quantity, String description, String genre) {
        this.id = id; this.title = title; this.author = author;
        this.price = price; this.quantity = quantity;
        this.description = description; this.genre = genre;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    @Override public String toString() {
        return "Item{id=" + id + ", title='" + title + "'}";
    }
}
