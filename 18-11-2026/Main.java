import java.util.Scanner;
class InsufficientFundsException extends Exception {
    private double shortfall;

    public InsufficientFundsException(double shortfall) {
        super("Insufficient balance!");
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}
class DailyLimitExceededException extends Exception {
    public DailyLimitExceededException(String message) {
        super(message);
    }
}

class BankAccount {

    private double balance = 5000;
    private double dailyLimit = 10000;
    private double withdrawnToday = 0;

    public void deposit(double amount)
            throws InvalidAmountException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Amount must be greater than zero.");
        }

        balance += amount;
        System.out.println("Deposit successful!");
        System.out.println("Balance: " + balance);
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
            InsufficientFundsException,
            DailyLimitExceededException {

        if (amount <= 0) {
            throw new InvalidAmountException(
                "Amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                amount - balance);
        }

        if (withdrawnToday + amount > dailyLimit) {
            throw new DailyLimitExceededException(
                "Daily withdrawal limit exceeded!");
        }

        balance -= amount;
        withdrawnToday += amount;

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }

    public void displayBalance() {
        System.out.println("Current balance: " + balance);
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 4) {
                System.out.println("Thank you for using ATM!");
                break;
            }

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double deposit = sc.nextDouble();
                        account.deposit(deposit);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double withdraw = sc.nextDouble();
                        account.withdraw(withdraw);
                        break;

                    case 3:
                        account.displayBalance();
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InvalidAmountException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InsufficientFundsException e) {

                System.out.println("Error: " + e.getMessage());
                System.out.println(
                    "You are short by: " + e.getShortfall());

            } catch (DailyLimitExceededException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (java.util.InputMismatchException e) {

                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }

            System.out.println("You can try again!");

        }
        sc.close();
    }
}