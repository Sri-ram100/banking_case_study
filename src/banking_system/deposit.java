package banking_system;
import java.util.Scanner;

public class deposit {

public static void main(String[] args) {

        double balance = 5000.0;  
        Scanner sc = new Scanner(System.in);

        System.out.println("Current Balance: ₹" + balance);
        System.out.print("Enter amount to deposit: ₹");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Invalid amount!");
        } 
        else {
            balance += amt;
            System.out.println("Deposit successful!");
            System.out.println("Updated Balance: ₹" + balance);
        }

        sc.close();
    }


}
