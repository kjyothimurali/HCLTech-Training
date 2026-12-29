package com.banking.account;
import com.banking.exception.InsufficientBalanceException;
public class SalaryAccount extends Account {
    private double minimumBalance;
    // TODO: Create constructor and call super(...).
    public SalaryAccount(){
        super();
        this.minimumBalance=0;
    }
    public SalaryAccount(String accountHolder,double balance,double minimumBalance) {
        super(accountHolder,balance);
        this.minimumBalance=minimumBalance;
    }
    public double getMinimumBalance() {
        return minimumBalance;
    }
    public void setMinimumBalance(double minimumBalance) {
        this.minimumBalance = minimumBalance;
    }
    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if(amount<=0){
            throw new InsufficientBalanceException("Amount must be greater than zero.");
        }
        if(getBalance()-amount<minimumBalance){
            throw new InsufficientBalanceException("Insufficient balance in SalaryAccount "+getAccountNumber()+". Available: "+getBalance()+", MinRequired:"+minimumBalance);
        }
        setBalance(getBalance() - amount);
    }
    @Override
    public String toString() {
        return super.toString()+" AccountType=Salary, MinBal= "+minimumBalance;
    }
}
