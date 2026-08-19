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

        int choice;
        do{
            System.out.println("---------Menu-----------");
            System.out.println("1.Display Complete Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");
            System.out.println("Enter your choice: ");
               choice = scanner.nextInt();
        switch(choice){
            case 1: bank.displayBankDetails();
                    bank.displayUserDetails();
                    bank.displayAccountDetails();
                    break;
            case 2: System.out.println("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    boolean depositSuccess = bank.deposit(depositAmount);
                    if(depositSuccess){
                        System.out.println("Deposit successful. New balance: " + bank.checkBalance());
                    }
                else{
                    System.out.println("Deposit failed. Please enter a valid amount.");

                }
                break;
            case 3: System.out.println("Enter the Withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    boolean withdrewSuccess = bank.withdraw(withdrawAmount);
                    if(withdrewSuccess){
                        System.out.println("Withdrawal successful. New balance: " + bank.checkBalance());
                    }
                    else{
                        System.out.println("withdrawal failed. Please enter a valid amount.");

                    }
                    break;
            case 4: double bankBalance = bank.checkBalance();
                    System.out.println("Current Balance: " + bankBalance);
                    break;
            case 5: accountSummary = bank.accountSummary();
                    System.out.println(accountSummary);
                    break;
            case 6: System.out.println("Enter required Minimum Balance: ");
                    double requiredMinimumBalance = scanner.nextDouble();
                    boolean isMinimumBalanceMaintained = bank.hasMinimumBalance(requiredMinimumBalance);
                    if(isMinimumBalanceMaintained){
                        System.out.println("Minimum balance is maintained.");
                    }
                    else{
                        System.out.println("Minimum balance is not maintained.");
                    }
                    break;
            case 0: System.out.println("Exiting the Apllication. Thank you for using our services.");
                    break;
                    }
                }while (choice != 0);


        scanner.close();
    }
}