package newOOPS.encapsulation;

public class BankAccount {

    private double balance;

//    BankAccount(){}

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        }

    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

}

class Main2 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(3000);
        account.withdraw(400);

        System.out.println(account.getBalance());

    }
}
