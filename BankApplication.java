import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Receive account information
        String bankName = scanner.nextLine();

        int userId = scanner.nextInt();
        scanner.nextLine();

        String userName = scanner.nextLine();

        long accountNumber = scanner.nextLong();
        scanner.nextLine();

        String accountType = scanner.nextLine();

        double openingBalance = scanner.nextDouble();

        Bank bank = new Bank(bankName, userId, userName,
                accountNumber, accountType, openingBalance);

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        String accountSummary = bank.accountSummary();
        System.out.println(accountSummary);

        double minBalance = scanner.nextDouble();

        boolean isMinBalanceMaintained = bank.hasMinimumBalance(minBalance);

        if (isMinBalanceMaintained) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        scanner.close();
    }
}