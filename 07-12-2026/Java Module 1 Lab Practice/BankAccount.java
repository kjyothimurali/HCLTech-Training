import java.util.Scanner;

class InsufficientFundsException extends Exception {
    private double shortfall;

    public InsufficientFundsException(double shortfall) {
        super("Insufficient funds. Shortfall: Rs." + shortfall);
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

public class BankAccount {
    private double balance = 10000;
    private double dailyLimit = 5000;
    private double withdrawnToday = 0;

    public void deposit(double amount)
            throws InvalidAmountException {
        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new InvalidAmountException("Invalid deposit amount.");
        }

        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount)
            throws InvalidAmountException,
            InsufficientFundsException,
            DailyLimitExceededException {

        if (amount <= 0 || !Double.isFinite(amount)) {
            throw new InvalidAmountException("Invalid withdrawal amount.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }

        if (withdrawnToday + amount > dailyLimit) {
            throw new DailyLimitExceededException(
                    "Daily withdrawal limit exceeded.");
        }

        balance -= amount;
        withdrawnToday += amount;

        System.out.println("Withdrawal successful.");
    }

    public void displayBalance() {
        System.out.println("Available Balance: Rs." + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        account.deposit(Double.parseDouble(sc.nextLine()));
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        account.withdraw(Double.parseDouble(sc.nextLine()));
                        break;

                    case 3:
                        account.displayBalance();
                        break;

                    case 4:
                        System.out.println("Thank you for banking.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InvalidAmountException |
                     InsufficientFundsException |
                     DailyLimitExceededException e) {
                System.out.println(e.getMessage());
                System.out.println("Please try again.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }
}