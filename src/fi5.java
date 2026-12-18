
import java.util.Scanner;

class BankAccount {
    int accountNumber;
    int balance;

    BankAccount(int accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = accountNumber;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }
}

public class fi5{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int initialBalance = sc.nextInt();

        BankAccount account = new BankAccount(initialBalance);

        while (sc.hasNext()) {
            String operation = sc.next();
            int amount = sc.nextInt();

            if (operation.equals("deposit")) {
                account.deposit(amount);
            } else if (operation.equals("withdraw")) {
                account.withdraw(amount);
            }
        }

        System.out.println(account.balance);
    }
}
