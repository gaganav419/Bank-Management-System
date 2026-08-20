public class Bank {
    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;


    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
    this.userId = userId;
    this.userName = userName;
    this.accountNumber = accountNumber;
    this.accountType =  accountType;
    this.balance = balance;

    }
    void displayBankDetails(){
        System.out.println("Bank Name: " + bankName);
    }
    void displayUserDetails(){
        System.out.println("User Id : " + userId);
        System.out.println("User Name : " + userName);

    }
    void displayAccountDetails(){
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Type : " + accountType);
        System.out.println(" Current Balance : " + balance);

    }
    String accountSummary(){
        String accountSummary = "Bank Name: " + bankName + "\nUser Name: " + userName + "\nAccount Number: " + accountNumber + "\nAccount Type: " + accountType + "\n Balance: " + balance;
        return accountSummary;

    }
    boolean hasMinimumBalance(double minimumBalance){
        boolean res = false;
        if(balance >= minimumBalance){
            res = true;
        }
        return res;
    }
     boolean deposit(double amount){
        if(amount > 0){
            balance +=amount;
            return true;
        }
        return false;
    }
        boolean withdraw(double amount){
            if(amount > 0 && amount <= balance){
                balance -= amount;
                return true;
            }
            return false;
        }
        double checkBalance(){
            return balance;
        }

        // ----- New: Account-Matching Method -----
        boolean matchesAccountNumber(long searchAccountNumber){
            return this.accountNumber == searchAccountNumber;
        }

        // ----- New: Complete-Details Method -----
        void displayCompleteDetails(){
            displayBankDetails();
            displayUserDetails();
            displayAccountDetails();
        }
}