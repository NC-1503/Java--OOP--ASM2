public class Employee {
    private int id;
    private String name;
    private double salary;

    private static int employeeCount = 0;
    private static int nextId = 1000;
    public static String companyName = "TechCorp";
    private static double totalSalary = 0;

    public Employee(String name, double salary) {
        this.id = nextId;
        nextId++;
        this.name = name;
        this.salary = salary;
        employeeCount++;
        totalSalary += salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Ten khong hop le!");
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            totalSalary -= this.salary;
            this.salary = salary;
            totalSalary += this.salary;
        } else {
            System.out.println("Luong khong the am!");
        }
    }

    public void raiseSalary(double percent) {
        double luongMoi = this.salary * (1 + percent / 100);
        setSalary(luongMoi);
        System.out.println(name + " duoc tang luong " + percent + "% -> Luong moi: " + this.salary);
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public static double getTotalSalary() {
        return totalSalary;
    }

    public static double getAverageSalary() {
        if (employeeCount == 0) {
            return 0;
        }
        return totalSalary / employeeCount;
    }

    public static void changeCompanyName(String newName) {
        companyName = newName;
        System.out.println("Ten cong ty da doi thanh: " + companyName);
    }

    // In thong tin nhan vien
    public void displayInfo() {
        System.out.println("ID: " + id + " | Ten: " + name + " | Luong: " + salary);
    }
}