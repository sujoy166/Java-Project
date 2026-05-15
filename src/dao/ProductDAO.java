package dao;

import model.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProductDAO {
    private static ArrayList<Product> productList = new ArrayList<>();
    private static int nextId = 13;

    static {
        // Pre-load 12 seed products
        productList.add(new Product(1, "COSRX Snail Mucin Serum", "COSRX", "South Korea", "Serum",
                "Advanced hydrating serum with snail secretion filtrate",
                "Snail Secretion Filtrate, Glycerin, Betaine",
                1850, 50, "cosrx_snail_mucin.png"));

        productList.add(new Product(2, "Laneige Water Sleeping Mask", "Laneige", "South Korea", "Mask",
                "Intensive hydrating mask for overnight treatment",
                "Water, Glycerin, Propylene Glycol, Hyaluronic Acid",
                2200, 45, "laneige_sleeping_mask.png"));

        productList.add(new Product(3, "SK-II Facial Treatment Essence", "SK-II", "Japan", "Toner",
                "Premium essence with Pitera for brightening and smoothing",
                "Pitera, Water, Methylpropanediol, Glycerin",
                7500, 30, "skii_essence.png"));

        productList.add(new Product(4, "Hada Labo Gokujyun Lotion", "Hada Labo", "Japan", "Toner",
                "Lightweight hydrating toner with hyaluronic acid",
                "Hyaluronic Acid, Glycerin, Water",
                1600, 60, "hada_labo_lotion.png"));

        productList.add(new Product(5, "Tatcha The Water Cream", "Tatcha", "Japan", "Moisturizer",
                "Lightweight, hydrating facial moisturizer",
                "Water, Glycerin, Bladderwrack Extract",
                4800, 40, "tatcha_water_cream.png"));

        productList.add(new Product(6, "La Roche-Posay Cicaplast Baume", "La Roche-Posay", "France", "Moisturizer",
                "Soothing moisturizer for sensitive skin",
                "Niacinamide, Ceramides, Thermal Spring Water",
                2900, 55, "laroche_cicaplast.png"));

        productList.add(new Product(7, "Vichy Mineral 89 Booster", "Vichy", "France", "Serum",
                "Mineral-enriched hydrating booster serum",
                "Volcanic Water, Hyaluronic Acid, Salicylic Acid",
                3100, 48, "vichy_mineral89.png"));

        productList.add(new Product(8, "Some By Mi AHA BHA PHA Toner", "Some By Mi", "South Korea", "Toner",
                "Chemical exfoliating toner with triple acids",
                "AHA, BHA, PHA, Glycerin, Fermented Plant Extract",
                1750, 52, "somebymi_toner.png"));

        productList.add(new Product(9, "Innisfree Green Tea Seed Serum", "Innisfree", "South Korea", "Serum",
                "Antioxidant serum with green tea extract",
                "Green Tea Seed Oil, Glycerin, Water",
                2400, 58, "innisfree_green_tea.png"));

        productList.add(new Product(10, "Biore UV Aqua Rich Sunscreen", "Biore", "Japan", "Sunscreen",
                "Lightweight UV protection with aqua essence",
                "Zinc Oxide, Water, Glycerin, UV Filters",
                1200, 70, "biore_sunscreen.png"));

        productList.add(new Product(11, "Neutrogena Hydro Boost Gel", "Neutrogena", "USA", "Moisturizer",
                "Hydrating gel moisturizer with hyaluronic acid",
                "Hyaluronic Acid, Glycerin, Water",
                2100, 65, "neutrogena_hydro_boost.png"));

        productList.add(new Product(12, "The Ordinary Niacinamide 10%", "The Ordinary", "Canada", "Serum",
                "High-strength niacinamide serum for pore minimizing",
                "Niacinamide, Zinc PCA, Squalane",
                950, 80, "theordinary_niacinamide.png"));
    }

    // ──── CRUD OPERATIONS ────

    public static List<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }

    public static Product getById(int id) {
        return productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public static void addProduct(Product product) {
        // Assign new ID if not set
        if (product.getId() <= 0) {
            product.setId(nextId++);
        } else {
            // Update nextId if necessary
            if (product.getId() >= nextId) {
                nextId = product.getId() + 1;
            }
        }
        productList.add(product);
    }

    public static void updateProduct(Product product) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == product.getId()) {
                productList.set(i, product);
                return;
            }
        }
    }

    public static void deleteProduct(int id) {
        productList.removeIf(p -> p.getId() == id);
    }

    public static List<Product> searchByName(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllProducts();
        }
        String lowerQuery = query.toLowerCase();
        return productList.stream()
                .filter(p -> p.getName().toLowerCase().contains(lowerQuery) ||
                           p.getBrand().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public static List<Product> filterByCategory(String category) {
        if (category == null || category.equals("All Categories")) {
            return getAllProducts();
        }
        return productList.stream()
                .filter(p -> p.getCategory().equals(category))
                .collect(Collectors.toList());
    }

    public static List<Product> filterByOrigin(String origin) {
        if (origin == null || origin.equals("All Origins")) {
            return getAllProducts();
        }
        return productList.stream()
                .filter(p -> p.getOrigin().equals(origin))
                .collect(Collectors.toList());
    }

    public static List<Product> getTopProducts(int count) {
        return productList.stream()
                .limit(count)
                .collect(Collectors.toList());
    }

    public static List<String> getCategories() {
        List<String> categories = new ArrayList<>();
        categories.add("All Categories");
        productList.stream()
                .map(Product::getCategory)
                .distinct()
                .forEach(categories::add);
        return categories;
    }

    public static List<String> getOrigins() {
        List<String> origins = new ArrayList<>();
        origins.add("All Origins");
        productList.stream()
                .map(Product::getOrigin)
                .distinct()
                .forEach(origins::add);
        return origins;
    }

    public static int getNextId() {
        return nextId++;
    }
}
