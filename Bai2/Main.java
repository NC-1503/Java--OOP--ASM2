public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        System.out.println("=== HCN 1: khong tham so ===");
        r1.displayInfo();

        Rectangle r2 = new Rectangle(5);
        System.out.println("=== HCN 2: 1 tham so (canh = 5) ===");
        r2.displayInfo();

        Rectangle r3 = new Rectangle(4, 7);
        System.out.println("=== HCN 3: 2 tham so (4 x 7) ===");
        r3.displayInfo();

        Rectangle r4 = new Rectangle(r3);
        System.out.println("=== HCN 4: ban sao cua HCN3 ===");
        r4.displayInfo();

        System.out.println("=== Scale HCN2 len x3 ===");
        r2.scale(3);
        r2.displayInfo();
    }
}
