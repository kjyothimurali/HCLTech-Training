package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
import com.banking.transaction.TransactionOperations;
public abstract class Account implements TransactionOperations, Comparable<Account> {
    private static int accid=500000;
    private String accountNumber;
    private String accountHolder;
    private double balance;
    public Account(){
        this.accountNumber="acc_"+(++accid);
        this.accountHolder="New Account-No Name";
        this.balance=0;
    }
    // TODO: Create parameterized constructor.
    public Account(String accountHolder, double balance) {
        this.accountNumber="acc_"+(++accid);
        this.accountHolder=accountHolder;
        this.balance=Math.max(0,balance);
    }

    // TODO: Generate getters; do not expose a public balance setter.
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }
    protected void setBalance(double balance) {
        this.balance = balance;
    }
    // TODO: Implement deposit() with input validation.
    @Override
    public void deposit(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Amount is invalid.");
        }
        this.balance+=amount;
    }
    // TODO: Declare abstract withdraw().
    @Override
    public abstract void withdraw(double amount)throws InsufficientBalanceException;
    // TODO: Implement compareTo() to sort by account number.
    @Override
    public int compareTo(Account other){
        return this.accountNumber.compareTo(other.accountNumber);
    }
    // TODO: Add displayAccountDetails().
    @Override
    public String toString(){
        return "AccountNumber: "+this.accountNumber+" AccountHolder: "+this.accountHolder+" Balance: "+this.balance;
    }
}