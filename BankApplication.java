
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Bank Name: ");
        String bankName = scan.nextLine();
        System.out.println("Enter User ID: ");
        int userId = scan.nextInt();
        System.out.println("Enter User Name: ");
        scan.nextLine();
        String userName = scan.nextLine();
        System.out.println("Enter Account Number: ");
        long accountNumber = scan.nextLong();

        System.out.println("Enter Account Type: ");
        scan.nextLine();
        String accountType = scan.nextLine();
        System.out.println("Enter Balance: ");
        double balance = scan.nextDouble();
        System.out.println("Enter Minimum Balance: ");
        double minimumBalanced = scan.nextDouble();

        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        String accountSummary = bank.accountSummary();
        System.out.println("--------Account Summary------- ");
        System.out.println(accountSummary);

        boolean minimumBalance = bank.hasMinimumBalance(minimumBalanced);
        if (minimumBalance == true) {
            System.out.println("Minimum Balance is Maintained");
        } else {
            System.out.println("Minimum Balance is Not Maintained");
        }

        System.out.println("Enter Diposite Amount : ");
        double dipositAmount = scan.nextDouble();
        System.out.println("Enter Withdraw Amount : ");
        double withdrawAmount = scan.nextDouble();
        
        boolean diposit = bank.diposit(dipositAmount);
        System.out.println("Is Deposite Success : " + diposit);
        boolean withdraw = bank.withdraw(withdrawAmount);
        System.out.println("Is Withdraw Success : " + withdraw);
        double bal = bank.checkBalance();
        System.out.println("Current Balance : " + bal);

    }
}
