import model.Product;

public class Main {
    public static void main(String[] args) {

        Product sp1 = new Product();
        Product sp2 = new Product("But Bi Thieu Long", 5000);
        Product sp3 = new Product("Sach Giao Khoa Toan 12", 45000, 100);
        Product sp4 = new Product("Vo Kem", 8000, 200);

        System.out.println("=== Danh sach san pham ===");
        sp1.displayInfo();
        sp2.displayInfo();
        sp3.displayInfo();
        sp4.displayInfo();
        System.out.println();
        System.out.println("Kiem tra ma san pham tu dong: P-0001, P-0002, P-0003, P-0004");
        System.out.println();

        System.out.println("=== Giao dich ===");
        sp3.sell(20);
        sp4.sell(50);
        sp2.restock(500);
        sp3.sell(200);
        System.out.println();
        System.out.println(Product.getStoreReport());
        System.out.println();

        Product[] tatCaSanPham = {sp2, sp3, sp4};
        Product.applyGlobalPromotion(tatCaSanPham, 15);
        System.out.println();

        sp1.discontinue();
        System.out.println("Tong san pham sau discontinue: " + Product.getTotalProducts());
    }
}
