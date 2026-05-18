package model;

import util.ProductValidator;

public class Product {
    private String productCode;
    private String name;
    private double price;
    private int quantity;

    private static int counter = 1;
    private static int totalProducts = 0;
    private static double totalRevenue = 0;

    private static String generateCode() {
        String code = String.format("P-%04d", counter);
        counter++;
        return code;
    }

    public Product() {
        this.productCode = generateCode();
        this.name = "Unknown";
        this.price = 0;
        this.quantity = 0;
        totalProducts++;
    }

    public Product(String name, double price) {
        this.productCode = generateCode();
        this.name = ProductValidator.isValidName(name) ? name : "Unknown";
        this.price = ProductValidator.isValidPrice(price) ? price : 0;
        this.quantity = 0;
        totalProducts++;
    }

    public Product(String name, double price, int quantity) {
        this.productCode = generateCode();
        this.name = ProductValidator.isValidName(name) ? name : "Unknown";
        this.price = ProductValidator.isValidPrice(price) ? price : 0;
        this.quantity = ProductValidator.isValidQuantity(quantity) ? quantity : 0;
        totalProducts++;
    }

    public String getProductCode() { return productCode; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setName(String name) {
        if (ProductValidator.isValidName(name)) {
            this.name = name;
        } else {
            System.out.println("Ten san pham khong hop le!");
        }
    }

    public void setPrice(double price) {
        if (ProductValidator.isValidPrice(price)) {
            this.price = price;
        } else {
            System.out.println("Gia san pham phai >= 0!");
        }
    }

    public void setQuantity(int quantity) {
        if (ProductValidator.isValidQuantity(quantity)) {
            this.quantity = quantity;
        } else {
            System.out.println("So luong phai >= 0!");
        }
    }

    public void sell(int amount) {
        if (amount <= 0) {
            System.out.println("So luong ban phai > 0!");
            return;
        }
        if (amount > quantity) {
            System.out.println("Khong du hang! Ton kho hien tai: " + quantity);
            return;
        }
        quantity -= amount;
        totalRevenue += (double) amount * price;
        System.out.println("Ban " + amount + " " + name + ". Doanh thu tang them: " + (amount * price));
    }

    public void restock(int amount) {
        if (amount <= 0) {
            System.out.println("So luong nhap phai > 0!");
            return;
        }
        quantity += amount;
        System.out.println("Nhap them " + amount + " " + name + ". Ton kho hien tai: " + quantity);
    }

    // In thong tin san pham
    public void displayInfo() {
        System.out.println("[" + productCode + "] " + name + " | Gia: " + price + " | Ton kho: " + quantity);
    }

    public void applyPromotion(double discountPercent) {
        if (discountPercent > 0 && discountPercent < 100) {
            price = price * (1 - discountPercent / 100);
            System.out.println("Ap dung giam gia " + discountPercent + "% cho " + name + " -> Gia moi: " + price);
        } else {
            System.out.println("Phan tram giam gia khong hop le!");
        }
    }

    public static void applyGlobalPromotion(Product[] products, double discountPercent) {
        System.out.println("=== Ap dung giam gia " + discountPercent + "% cho tat ca ===");
        for (Product p : products) {
            p.applyPromotion(discountPercent);
        }
    }

    public void discontinue() {
        System.out.println("San pham [" + productCode + "] " + name + " da ngung kinh doanh.");
        System.out.println("(Ghi chu: tong so san pham duoc giu nguyen de luu lich su)");
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }


    public static String getStoreReport() {
        return "===== BAO CAO CUA HANG =====\n"
             + "Tong san pham da tao: " + totalProducts + "\n"
             + "Tong doanh thu: " + totalRevenue + " VND\n"
             + "============================";
    }
}
