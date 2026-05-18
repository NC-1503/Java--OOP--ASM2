public class Main {
    public static void main(String[] args) {
        Book sach1 = new Book();
        System.out.println("=== Sach 1 (mac dinh) ===");
        sach1.displayInfo();

        Book sach2 = new Book("Lap Trinh Huong Doi Tuong", "Nguyen Van A", 2023, 150000);
        System.out.println("=== Sach 2 (co tham so) ===");
        sach2.displayInfo();

        Book sach3 = new Book("Java Co Ban", "Tran Thi B");
        System.out.println("=== Sach 3 (chi title + author) ===");
        sach3.displayInfo();

        System.out.println("=== Giam gia 10% cho sach 2 ===");
        sach2.applyDiscount(10);
        sach2.displayInfo();
    }
}
