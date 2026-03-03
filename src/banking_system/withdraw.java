
package banking_system;
import java.util.Scanner;


public class withdraw {

public static void main(String[] args) {

        double balance = 5000.0;  
        Scanner sc = new Scanner(System.in);

        System.out.println("Current Balance: ₹" + balance);
        System.out.print("Enter amount to withdraw: ₹");
        double amt = sc.nextDouble();

        if (amt <= 0) {
            System.out.println("Invalid amount!");
        } 
        else if (amt > balance) {
            System.out.println("Insufficient balance!");
        } 
        else {
            balance -= amt;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: ₹" + balance);
        }

        sc.close();
    }


}
