package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
public class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;
    // TODO: Create constructor and call super(...).
    public SavingsAccount(){
        super();
        this.minimumBalance=1000.0;
        this.interestRate=0.04;
    }
    public SavingsAccount(String accountHolder,double balance,double minimumBalance,double interestRate) {
        super(accountHolder,balance);
        this.minimumBalance=minimumBalance;
        this.interestRate=interestRate;
    }
    public double getMinimumBalance() {
        return minimumBalance;
    }
    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if(amount<=0){
            throw new InsufficientBalanceException("Withdrawal amount must be greater than zero.");
        }
        if(getBalance()-amount<minimumBalance){
            throw new InsufficientBalanceException("Insufficient balance in SavingsAccount "+getAccountNumber()+". Minimum balance of "+minimumBalance+" must be maintained.");
        }
        setBalance(getBalance()-amount);
    }
    // TODO: Implement calculateInterest().
    public double calculateInterest(){
        return getBalance()*interestRate;
    }
    @Override
    public String toString(){
        return super.toString() + " AccountType=Savings, MinBal="+minimumBalance+", InterestRate="+interestRate*100;
    }
}