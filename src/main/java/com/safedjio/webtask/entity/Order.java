package com.safedjio.webtask.entity;
import java.time.LocalDateTime;

public class Order extends AbstractEntity {
    private int userId;
    private int itemId;
    private int quantity;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private Item item;
    private User user;

    public Order() {}
    public Order(int id, int userId, int itemId, int quantity,
                 OrderStatus status, LocalDateTime createdAt) {
        this.id = id; this.userId = userId; this.itemId = itemId;
        this.quantity = quantity; this.status = status; this.createdAt = createdAt;
    }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    @Override public String toString() {
        return "Order{id=" + id + ", userId=" + userId + ", status=" + status + "}";
    }
}
