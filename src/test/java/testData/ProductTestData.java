package testData;

import java.util.ArrayList;
import java.util.List;

public class ProductTestData {
    
    /**
     * Product data for validation
     */
    public static class Product {
        public String name;
        public double price;
        public String description;
        
        public Product(String name, double price, String description) {
            this.name = name;
            this.price = price;
            this.description = description;
        }
    }

    /**
     * All products in SauceDemo
     */
    public static List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        
        products.add(new Product(
            "Sauce Labs Backpack",
            29.99,
            "Sturdy and waterproof Sly Pack"
        ));
        
        products.add(new Product(
            "Sauce Labs Bike Light",
            9.99,
            "A red light isn't the desired state in testing"
        ));
        
        products.add(new Product(
            "Sauce Labs Bolt T-Shirt",
            15.99,
            "Get your testing superhero on with the Sauce Labs bolt T-shirt"
        ));
        
        products.add(new Product(
            "Sauce Labs Fleece Jacket",
            49.99,
            "It's not a hoodie, but it's pretty close."
        ));
        
        products.add(new Product(
            "Sauce Labs Onesie",
            7.99,
            "Uh... yeah, there's an onesie in here. You have an onesie fetish?"
        ));
        
        products.add(new Product(
            "Test.allTheThings() T-Shirt (Red)",
            15.99,
            "This classic Sauce Labs t-shirt is perfect to wear when cozying up to your keyboard to automate a few tests."
        ));
        
        return products;
    }

    /**
     * Product categories (if needed in future)
     */
    public enum Category {
        ALL, BACKPACKS, BIKING, JACKETS, ONESIES, T_SHIRTS
    }

    /**
     * Sort options
     */
    public static List<String> getSortOptions() {
        List<String> sortOptions = new ArrayList<>();
        sortOptions.add("Name (A to Z)");
        sortOptions.add("Name (Z to A)");
        sortOptions.add("Price (low to high)");
        sortOptions.add("Price (high to low)");
        return sortOptions;
    }

    /**
     * Products sorted by name ascending
     */
    public static List<String> getProductsSortedByNameAsc() {
        List<String> sorted = new ArrayList<>();
        sorted.add("Sauce Labs Backpack");
        sorted.add("Sauce Labs Bike Light");
        sorted.add("Sauce Labs Bolt T-Shirt");
        sorted.add("Sauce Labs Fleece Jacket");
        sorted.add("Sauce Labs Onesie");
        sorted.add("Test.allTheThings() T-Shirt (Red)");
        return sorted;
    }

    /**
     * Products sorted by name descending
     */
    public static List<String> getProductsSortedByNameDesc() {
        List<String> sorted = new ArrayList<>();
        sorted.add("Test.allTheThings() T-Shirt (Red)");
        sorted.add("Sauce Labs Onesie");
        sorted.add("Sauce Labs Fleece Jacket");
        sorted.add("Sauce Labs Bolt T-Shirt");
        sorted.add("Sauce Labs Bike Light");
        sorted.add("Sauce Labs Backpack");
        return sorted;
    }

    /**
     * Products sorted by price low to high
     */
    public static List<String> getProductsSortedByPriceLowToHigh() {
        List<String> sorted = new ArrayList<>();
        sorted.add("Sauce Labs Onesie");         // $7.99
        sorted.add("Sauce Labs Bike Light");     // $9.99
        sorted.add("Sauce Labs Bolt T-Shirt");   // $15.99
        sorted.add("Test.allTheThings() T-Shirt (Red)"); // $15.99
        sorted.add("Sauce Labs Backpack");       // $29.99
        sorted.add("Sauce Labs Fleece Jacket");  // $49.99
        return sorted;
    }

    /**
     * Products sorted by price high to low
     */
    public static List<String> getProductsSortedByPriceHighToLow() {
        List<String> sorted = new ArrayList<>();
        sorted.add("Sauce Labs Fleece Jacket");  // $49.99
        sorted.add("Sauce Labs Backpack");       // $29.99
        sorted.add("Sauce Labs Bolt T-Shirt");   // $15.99
        sorted.add("Test.allTheThings() T-Shirt (Red)"); // $15.99
        sorted.add("Sauce Labs Bike Light");     // $9.99
        sorted.add("Sauce Labs Onesie");         // $7.99
        return sorted;
    }
}
