package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
public class CurrentAccount extends Account {
    private double overdraftLimit;
    // TODO: Create constructor and call super(...).
    public CurrentAccount(){
        super();
        this.overdraftLimit=5000;
    }
    public CurrentAccount(String accountHolder,double balance,double overdraftLimit) {
        super(accountHolder,balance);
        this.overdraftLimit=overdraftLimit;
    }
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public void withdraw(double amount)throws InsufficientBalanceException {
        // TODO: Allow withdrawal only within the overdraft limit.
        // TODO: Update balance safely.
        if(amount<=0){
            throw new InsufficientBalanceException("Amount must be greater than zero.");
        }
        if(getBalance()+overdraftLimit<amount){
            throw new InsufficientBalanceException("Overdraft limit exceeded for CurrentAccount "+getAccountNumber()+". Max withdrawable:"+(getBalance()+overdraftLimit));
        }
        setBalance(getBalance()-amount);
    }
    @Override
    public String toString(){
        return super.toString()+" AccountType=Current, OverdraftLimit="+overdraftLimit;
    }
}