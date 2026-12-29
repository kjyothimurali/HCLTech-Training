import java.util.*;
class InsufficientFundsException extends Exception{
    private double shortfallAmount;
    public InsufficientFundsException(double shortfallAmount){
        super("Insufficient balance!");
        this.shortfallAmount=shortfallAmount;
    }
    public double getShortfallAmount(){
        return shortfallAmount;
    }
}
class InvalidAmountException extends Exception{
    public InvalidAmountException(String message){
        super(message);
    }
}
class DailyLimitExceededException extends Exception{
    public DailyLimitExceededException(String message){
        super(message);
    }
}
class BankAccount{
    private double balance;
    private double dailyWithdrawn;
    private final double DAILY_LIMIT=10000;
    BankAccount(double balance){
        this.balance=balance;
        this.dailyWithdrawn=0;
    }
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException(
                "Deposit amount must be greater than zero."
            );
        }
        balance += amount;
        System.out.println("Deposit successful!");
        System.out.println("Current balance: " + balance);
    }
    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException, DailyLimitExceededException {
        if (amount <= 0) {
            throw new InvalidAmountException(
                "Withdrawal amount must be greater than zero."
            );
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        if (dailyWithdrawn + amount > DAILY_LIMIT) {
            throw new DailyLimitExceededException( "Daily withdrawal limit of " + DAILY_LIMIT + " exceeded. Remaining limit: " +(DAILY_LIMIT - dailyWithdrawn));
        }
        balance -= amount;
        dailyWithdrawn += amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Current balance: " + balance);
    }
    public double getBalance() {
        return balance;
    }
}
public class Main {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(50000);
        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            try {
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();
                        try {
                            account.deposit(depositAmount);
                        }
                        catch (InvalidAmountException e) {
                            System.out.println("Error: " + e.getMessage());
                            System.out.println("Please try again.");
                        }
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = sc.nextDouble();
                        try {
                            account.withdraw(withdrawAmount);
                        }
                        catch (InsufficientFundsException e) {
                            System.out.println("Error: " + e.getMessage());
                            System.out.println("Shortfall amount: " + e.getShortfallAmount());
                            System.out.println("Please try again.");
                        }
                        catch (InvalidAmountException | DailyLimitExceededException e) {
                            System.out.println("Error: " + e.getMessage());
                            System.out.println("Please try again.");
                        }
                        break;
                    case 3:
                        System.out.println(
                            "Current balance: " + account.getBalance()
                        );
                        break;
                    case 4:
                        System.out.println("Thank you for banking!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
            catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }
        }
    }
}