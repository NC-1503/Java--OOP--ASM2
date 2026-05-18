public class Main {
    public static void main(String[] args) {

        BankAccount tk1 = new BankAccount("123456781234", "Nguyen Van A", 500000);
        tk1.displayInfo();
        System.out.println();

        tk1.deposit(234000);

        tk1.withdraw(188000);

        tk1.withdraw(9999999);

        tk1.deposit(-20000);

        System.out.println();
        tk1.displayInfo();

        System.out.println();

        BankAccount tk2 = new BankAccount("787878787878"Bui Thi A", -2000);
        tk2.displayInfo();
        System.out.println();

        System.out.println("=== Chuyen tien tu tk1 sang tk2 ===");
        tk1.transfer(tk2, 88888);
        tk1.displayInfo();
        tk2.displayInfo();
    }
}
