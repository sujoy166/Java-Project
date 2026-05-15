package model;

public class Product {
    private int id;
    private String name;
    private String brand;
    private String origin;           // e.g., "South Korea", "Japan", "France"
    private String category;         // e.g., "Serum", "Toner", "Moisturizer", "Sunscreen"
    private String description;
    private String ingredients;
    private double price;
    private int stock;
    private String imagePath;        // relative path to /resources/images/

    public Product(int id, String name, String brand, String origin, String category,
                   String description, String ingredients, double price, int stock, String imagePath) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.origin = origin;
        this.category = category;
        this.description = description;
        this.ingredients = ingredients;
        this.price = price;
        this.stock = stock;
        this.imagePath = imagePath;
    }

    // ──── GETTERS ────
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public String getOrigin() {
        return origin;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getIngredients() {
        return ingredients;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getImagePath() {
        return imagePath;
    }

    // ──── SETTERS ────
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return String.format("%s by %s (%s) - ৳%.2f", name, brand, origin, price);
    }
}
