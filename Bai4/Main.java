public class Main {
    public static void main(String[] args) {
        Employee nv1 = new Employee("Nguyen Van A", 15000000);
        Employee nv2 = new Employee("Tran Thi B", 20000000);
        Employee nv3 = new Employee("Le Van C", 18000000);

        System.out.println("=== Danh sach nhan vien ===");
        nv1.displayInfo();
        nv2.displayInfo();
        nv3.displayInfo();
        System.out.println();

        System.out.println("Cong ty: " + Employee.companyName);
        System.out.println("Tong so nhan vien: " + Employee.getEmployeeCount());
        System.out.println("Tong luong: " + Employee.getTotalSalary());
        System.out.println("Luong trung binh: " + Employee.getAverageSalary());
        System.out.println();

        System.out.println("=== Tang luong nv1 ===");
        System.out.println("Total truoc: " + Employee.getTotalSalary());
        nv1.setSalary(18000000);
        System.out.println("Total sau: " + Employee.getTotalSalary());
        System.out.println();

        System.out.println("=== Tang luong 10% cho nv2 ===");
        nv2.raiseSalary(10);
        System.out.println("Tong luong sau tang: " + Employee.getTotalSalary());

        System.out.println();
        Employee.changeCompanyName("SuperTech JSC");
        System.out.println("Cong ty hien tai: " + Employee.companyName);
    }
}
