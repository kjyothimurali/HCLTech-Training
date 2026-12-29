package com.banking.main;
import com.banking.account.Account;
import com.banking.account.CurrentAccount;
import com.banking.account.SalaryAccount;
import com.banking.account.SavingsAccount;
import com.banking.customer.Customer;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.repository.AccountRepository;
import com.banking.service.AccountService;
import com.banking.service.TransactionService;
import com.banking.transaction.Transaction;
import com.banking.util.TransactionReport;
public class BankingApplication{
    public static void main(String[] args){
        Customer c1=new Customer("kjm","kjm@gmail.com","9999102928");
        Customer c2=new Customer("ram","ram@gmail.com","9994470998");
        Customer c3=new Customer("sam","sam@gmail.com","9994470997");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        SavingsAccount savings=new SavingsAccount(c1.getName(),15000,2000,0.045);
        CurrentAccount current=new CurrentAccount(c2.getName(),25000,10000);
        SalaryAccount salary=new SalaryAccount(c3.getName(),40000,0);
        System.out.println(savings);
        System.out.println(current);
        System.out.println(salary);
        AccountRepository<Account> accountRepo=new AccountRepository<>();
        TransactionService transactionService=new TransactionService();
        AccountService accountService = new AccountService(accountRepo,transactionService);
        accountService.createAccount(savings);
        accountService.createAccount(current);
        accountService.createAccount(salary);
        System.out.println("\n" + accountRepo);
        try{
            accountService.deposit(savings.getAccountNumber(),5000);
            accountService.withdraw(current.getAccountNumber(),30000);
            accountService.transfer(salary.getAccountNumber(),savings.getAccountNumber(),8000,"Monthly Savings");
            System.out.printf("Calculated Interest on Savings (%s): %f",savings.getAccountNumber(), savings.calculateInterest());
            transactionService.addPendingTransaction(new Transaction(salary.getAccountNumber(),"ATM_WITHDRAWAL",2500.00));
            transactionService.processTransactions();
        } 
        catch(InvalidAccountException | InsufficientBalanceException e){
            System.err.println("Handled Banking Exception: "+e.getMessage());
        }finally{
            System.out.println("\n"+transactionService);
            System.out.println("Transactions Sorted by Amount (Comparator):");
            for (Transaction tx:transactionService.sortByAmount()){
                System.out.println(tx);
            }
            TransactionReport report=new TransactionReport();
            report.generateReport(transactionService.getTransactions());
            System.out.println("\nTransaction report written to transactions.txt");
        }
    }
}
