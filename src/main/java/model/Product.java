package model;

/**
 * @author Admin
 */
public class Product {
    // Thuộc tính từ bảng Product
    private int proId;
    private String proName;
    private String proDescription;
    private int categoryId;
    private String imageUrl; // Thêm thuộc tính này

    // Thuộc tính từ bảng Pro_variance, Color và Size
    private int proVarianceId;
    private double price;
    private String colorName;
    private String sizeName;
    private String categoryName;

    // 1. Constructor không tham số (Bắt buộc để sử dụng new Product())
    public Product() {
    }

    public Product(int proId, String proName, String proDescription, int categoryId, String imageUrl, int proVarianceId, double price, String colorName, String sizeName) {
        this.proId = proId;
        this.proName = proName;
        this.proDescription = proDescription;
        this.categoryId = categoryId;
        this.imageUrl = imageUrl;
        this.proVarianceId = proVarianceId;
        this.price = price;
        this.colorName = colorName;
        this.sizeName = sizeName;
    }

    public Product(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    

    public int getProId() {
        return proId;
    }

    public void setProId(int proId) {
        this.proId = proId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public String getProDescription() {
        return proDescription;
    }

    public void setProDescription(String proDescription) {
        this.proDescription = proDescription;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getProVarianceId() {
        return proVarianceId;
    }

    public void setProVarianceId(int proVarianceId) {
        this.proVarianceId = proVarianceId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColorName() {
        return colorName;
    }

    public void setColorName(String colorName) {
        this.colorName = colorName;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }
    
}