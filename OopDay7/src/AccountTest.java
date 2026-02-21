import java.util.Scanner;

public class AccountTest {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter the initial balance: ");
        double balance=sc.nextDouble();

        System.out.print("enter amount to withdraw: ");
        double amount=sc.nextDouble();

        Account obj=new Account(balance, amount);
        obj.debit();



    }
}
