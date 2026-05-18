public class Book {
    // Bai 1: khai bao thuoc tinh cua sach
    String title;
    String author;
    int year;
    double price;

    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.year = 2000;
        this.price = 0;
    }

    public Book(String title, String author, int year, double price) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.year = 2026;
        this.price = 100000;
    }

    // In thong tin sach ra man hinh
    public void displayInfo() {
        System.out.println("Sach: " + title + " - Tac gia: " + author + " - Nam: " + year + " - Gia: " + price);
    }

    public void applyDiscount(double percent) {
        // tinh so tien giam
        double soTienGiam = price * percent / 100;
        price = price - soTienGiam;
        System.out.println("Da giam " + percent + "% -> Gia moi: " + price);
    }
}
