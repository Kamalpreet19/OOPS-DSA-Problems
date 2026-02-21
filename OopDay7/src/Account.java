import java.util.*;
public class Account {

    double balance;
    double amount;

    Account(double balance, double amount) {
        this.balance = balance;
        this.amount = amount;
    }


    public void debit() {
        if (amount <= balance && amount > 0) {
            balance = balance - amount;
            System.out.println("Balance after withdrawing: " + balance);
        } else {
            System.out.println("Debit amount exceeded account balance ");
        }

    }


}
