package com.banking.transaction;
import java.time.LocalDateTime;
public class Transaction {
    private static int txnid=1000;
    private String transactionId;
    private String accountNumber;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;
    // TODO: Create constructor; initialize transactionDate.
    public Transaction(){
        this.transactionId="TXN_"+(++txnid);
        this.accountNumber="";
        this.transactionType="Not defined";
        this.amount=0;
        this.transactionDate=LocalDateTime.now();
    }
    public Transaction(String accountNumber, String transactionType, double amount) {
        this.transactionId="TXN_"+(++txnid);
        this.accountNumber=accountNumber;
        this.transactionType=transactionType;
        this.amount=amount;
        this.transactionDate=LocalDateTime.now();
    }
    // TODO: Generate getters.
    public String getTransactionId() {
        return transactionId;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getTransactionType() {
        return transactionType;
    }
    public double getAmount() {
        return amount;
    }
    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    // TODO: Override toString() to format transaction details.
    @Override
    public String toString() {
        return "Transaction: "+this.transactionId+" AccountNumber: "+this.accountNumber+" Type of transaction: "+this.transactionType+" Date of Transaction: "+this.transactionDate;
    }
}
