
import java.util.Scanner;

public class multipleAccounts {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Number Of Account: ");
        int numberOfAccounts = scan.nextInt();
        Bank bankAccounts[] = new Bank[numberOfAccounts];

        for (int i = 0; i < bankAccounts.length; i++) {
            scan.nextLine();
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
            System.out.println("Enter Opening Balance: ");
            double balance = scan.nextDouble();

            bankAccounts[i] = new Bank(bankName, userId, userName, accountNumber, accountType, balance);
        }
        int choice;

        do {

            System.out.println("\n1. Display All Account Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scan.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i] != null) {
                            bankAccounts[i].displayCompleteDetails();
                        }
                    }
                    break;
                case 2:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i] != null) {
                            System.out.println("Enter Deposite Amount ");
                            double depositeAmount = scan.nextDouble();
                            boolean deposite = bankAccounts[i].diposit(depositeAmount);
                            System.out.println("Deposite Successed : " + deposite);

                            double bal = bankAccounts[i].checkBalance();
                            System.out.println("Balance: " + bal);

                        }
                    }
                    break;
                case 3:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i] != null) {
                            System.out.println("Enter Withdraw Ammount ");
                            double withdrawAmount = scan.nextDouble();
                            boolean withdraw = bankAccounts[i].withdraw(withdrawAmount);
                            System.out.println("Withdrawal Successed : " + withdraw);

                            double withdrawBal = bankAccounts[i].checkBalance();
                            System.out.println("Balance: " + withdrawBal);
                        }
                    }
                    break;
                case 4:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        double ballance = bankAccounts[i].checkBalance();
                        System.out.println("balance: " + ballance);
                    }
                    break;
                case 5:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        String summury = bankAccounts[i].accountSummary();
                        System.out.println("Account Summury : ");
                        System.out.println(summury);
                    }
                    break;
                case 6:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        System.out.println("Minimum Balance: ");
                        double minimumBalance = scan.nextDouble();
                        boolean res = bankAccounts[i].hasMinimumBalance(minimumBalance);
                        System.out.println("Maintains Requared Balance: " + res);
                    }
                    break;
                case 0:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        System.out.println("Exiting.....");
                    }
                    break;
                default:
                    System.out.println("Invalid Choice ");

            }

        } while (choice != 0);

    }

}
