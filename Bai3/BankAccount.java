public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;

        // Neu so du ban dau am thi gán = 0 va canh bao
        if (balance < 0) {
            System.out.println("Canh bao: So du khong the am! Da dat ve 0.");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setOwnerName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.ownerName = name;
        } else {
            System.out.println("Ten khong hop le!");
        }
    }
    // Nap tien
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nap thanh cong " + amount + " VND. So du hien tai: " + balance);
        } else {
            System.out.println("So tien nap phai lon hon 0!");
        }
    }
    // Rut tien
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("So tien rut phai lon hon 0!");
        } else if (amount > balance) {
            System.out.println("So du khong du! So du hien tai: " + balance);
        } else {
            balance -= amount;
            System.out.println("Rut thanh cong " + amount + " VND. So du hien tai: " + balance);
        }
    }
    // Chuyen tien
    public void transfer(BankAccount other, double amount) {
        System.out.println("Chuyen " + amount + " VND sang tai khoan " + other.getOwnerName() + "...");
        // Rut tien tu tai khoan nay
        if (amount <= 0) {
            System.out.println("So tien chuyen phai lon hon 0!");
            return;
        }
        if (amount > balance) {
            System.out.println("So du khong du de chuyen!");
            return;
        }
        balance -= amount;
        other.balance += amount;
        System.out.println("Chuyen thanh cong!");
    }

    // In thong tin tai khoan
    public void displayInfo() {
        String hiddenAccount = "****" + accountNumber.substring(accountNumber.length() - 4);
        System.out.println("--- Thong tin tai khoan ---");
        System.out.println("So TK: " + hiddenAccount);
        System.out.println("Chu TK: " + ownerName);
        System.out.println("So du: " + balance + " VND");
    }
}
