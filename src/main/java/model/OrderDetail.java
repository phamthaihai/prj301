package model;

public class OrderDetail {
    private int orderId;
    private int varianceId;
    private String productName;
    private String color;
    private String size;
    private int quantity;
    private double price;

    // --- Constructors ---
    public OrderDetail(String string, String string1, String string2, int aInt, double aDouble, double par) {
    }

    public OrderDetail(int orderId, int varianceId, String productName, String color, String size, int quantity, double price) {
        this.orderId = orderId;
        this.varianceId = varianceId;
        this.productName = productName;
        this.color = color;
        this.size = size;
        this.quantity = quantity;
        this.price = price;
    }

    // --- Getters & Setters ---
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getVarianceId() {
        return varianceId;
    }

    public void setVarianceId(int varianceId) {
        this.varianceId = varianceId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // --- Optional: method tính tổng tiền ---
    public double getTotalPrice() {
        return this.quantity * this.price;
    }
}
