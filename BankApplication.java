import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String bankName = scanner.nextLine();

        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter User Name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Enter Account Type: ");
        String accountType = scanner.nextLine();

        System.out.print("Enter Opening Balance: ");
        double openingBalance = scanner.nextDouble();

        Bank bank = new Bank(bankName, userId, userName,
                accountNumber, accountType, openingBalance);

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        String accountSummary = bank.accountSummary();
        System.out.println(accountSummary);

        scanner.nextLine();
        System.out.print("Enter Required Minimum Balance: ");
        double minimumBalance = scanner.nextDouble();

        boolean isMinimumBalanceMet = bank.hasMinimumBalance(minimumBalance);

        if (isMinimumBalanceMet) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        scanner.close();
    }
}