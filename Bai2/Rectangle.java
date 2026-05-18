public class Rectangle {
    double width;
    double height;

    public Rectangle() {
        this.width = 1;
        this.height = 1;
    }

    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(Rectangle other) {
        this.width = other.width;
        this.height = other.height;
    }

    // Tinh dien tich
    public double getArea() {
        return width * height;
    }

    // Tinh chu vi
    public double getPerimeter() {
        return 2 * (width + height);
    }

    // Kiem tra co phai hinh vuong
    public boolean isSquare() {
        return width == height;
    }

    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    // In thong tin
    public void displayInfo() {
        System.out.println("Chieu rong: " + width + " | Chieu cao: " + height);
        System.out.println("  Dien tich: " + getArea());
        System.out.println("  Chu vi: " + getPerimeter());
        System.out.println("  La hinh vuong: " + isSquare());
    }
}