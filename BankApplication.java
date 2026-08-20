import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of accounts to create: ");
        int numberOfAccounts = scanner.nextInt();
        scanner.nextLine();

        Bank[] bankAccounts = new Bank[numberOfAccounts];

        for (int i = 0; i < numberOfAccounts; i++) {

            System.out.println("\nEnter details for account " + (i + 1) + ":");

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
            scanner.nextLine();

            bankAccounts[i] = new Bank(bankName, userId, userName,
                    accountNumber, accountType, openingBalance);
        }

        int choice;
        do {
            System.out.println("---------Menu-----------");
            System.out.println("1.Display All Account Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < bankAccounts.length; i++) {
                        System.out.println("\n--- Account " + (i + 1) + " ---");
                        bankAccounts[i].displayCompleteDetails();
                    }
                    break;

                case 2: {
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    boolean depositSuccess = selectedAccount.deposit(depositAmount);
                    if (depositSuccess) {
                        System.out.println("Deposit successful. New balance: " + selectedAccount.checkBalance());
                    } else {
                        System.out.println("Deposit failed. Please enter a valid amount.");
                    }
                    break;
                }

                case 3: {
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Enter the Withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    boolean withdrewSuccess = selectedAccount.withdraw(withdrawAmount);
                    if (withdrewSuccess) {
                        System.out.println("Withdrawal successful. New balance: " + selectedAccount.checkBalance());
                    } else {
                        System.out.println("withdrawal failed. Please enter a valid amount.");
                    }
                    break;
                }

                case 4: {
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    double bankBalance = selectedAccount.checkBalance();
                    System.out.println("Current Balance: " + bankBalance);
                    break;
                }

                case 5: {
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    String accountSummary = selectedAccount.accountSummary();
                    System.out.println(accountSummary);
                    break;
                }

                case 6: {
                    System.out.println("Enter account number: ");
                    long selectedAccountNumber = scanner.nextLong();

                    Bank selectedAccount = null;
                    for (int i = 0; i < bankAccounts.length; i++) {
                        if (bankAccounts[i].matchesAccountNumber(selectedAccountNumber)) {
                            selectedAccount = bankAccounts[i];
                            break;
                        }
                    }

                    if (selectedAccount == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.println("Enter required Minimum Balance: ");
                    double requiredMinimumBalance = scanner.nextDouble();
                    boolean isMinimumBalanceMaintained = selectedAccount.hasMinimumBalance(requiredMinimumBalance);
                    if (isMinimumBalanceMaintained) {
                        System.out.println("Minimum balance is maintained.");
                    } else {
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;
                }

                case 0:
                    System.out.println("Exiting the Apllication. Thank you for using our services.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }
}
