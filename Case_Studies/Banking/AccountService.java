package com.banking.service;

import com.banking.account.Account;
import com.banking.exception.InsufficientBalanceException;
import com.banking.exception.InvalidAccountException;
import com.banking.repository.AccountRepository;
import com.banking.transaction.Transaction;

public class AccountService {
    private AccountRepository<Account> repository;
    private TransactionService transactionService;

    public AccountService() {
        this.repository=new AccountRepository<>();
        this.transactionService=new TransactionService();
    }
    public AccountService(AccountRepository<Account> repository) {
        this.repository=repository;
        this.transactionService=new TransactionService();
    }
    public AccountService(AccountRepository<Account> repository, TransactionService transactionService) {
        this.repository=repository;
        this.transactionService=transactionService;
    }
    public void createAccount(Account account) {
        repository.addAccount(account);
    }
    public Account searchAccount(String accountNumber) throws InvalidAccountException {
        Account account = repository.findAccount(accountNumber);
        if(account==null) {
            throw new InvalidAccountException("Account not found for Account Number: "+accountNumber);
        }
        return account;
    }
    public void deposit(String accountNumber,double amount) throws InvalidAccountException {
        Account account = searchAccount(accountNumber);
        account.deposit(amount);
        Transaction tx = new Transaction(accountNumber, "DEPOSIT", amount);
        transactionService.addTransaction(tx);
    }

    public void withdraw(String accountNumber,double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        Account account = searchAccount(accountNumber);
        account.withdraw(amount);
        Transaction tx = new Transaction(accountNumber, "WITHDRAWAL", amount);
        transactionService.addTransaction(tx);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        transfer(fromAccountNumber, toAccountNumber, amount, "Standard Fund Transfer");
    }

    // Overloaded transfer with remarks parameter
    public void transfer(String fromAccountNumber, String toAccountNumber, double amount, String remarks)
            throws InvalidAccountException, InsufficientBalanceException {
        if(fromAccountNumber.equals(toAccountNumber)) {
            throw new InvalidAccountException("Source and destination accounts cannot be the same.");
        }
        Account source=searchAccount(fromAccountNumber);
        Account destination=searchAccount(toAccountNumber);
        source.withdraw(amount);
        destination.deposit(amount);
        transactionService.addTransaction(
                new Transaction(fromAccountNumber, "TRANSFER_OUT (" + remarks + ")", amount));
        transactionService.addTransaction(
                new Transaction(toAccountNumber, "TRANSFER_IN (" + remarks + ")", amount));
    }
}
