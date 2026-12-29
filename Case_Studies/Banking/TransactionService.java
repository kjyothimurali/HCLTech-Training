package com.banking.service;
import com.banking.transaction.Transaction;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class TransactionService {
    private List<Transaction> transactions;
    private Queue<Transaction> pendingTransactions;

    public TransactionService() {
        this.transactions = new ArrayList<>();
        this.pendingTransactions = new LinkedList<>();
    }

    public TransactionService(List<Transaction> transactions) {
        this.transactions = new ArrayList<>(transactions);
        this.pendingTransactions = new LinkedList<>();
    }

    public void addTransaction(Transaction transaction) {
        if (transaction != null) {
            transactions.add(transaction);
        }
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void addPendingTransaction(Transaction transaction) {
        if (transaction != null) {
            pendingTransactions.offer(transaction);
        }
    }

    public void processTransactions() {
        while (!pendingTransactions.isEmpty()) {
            Transaction next = pendingTransactions.poll();
            if (next != null) {
                transactions.add(next);
            }
        }
    }
    // Sort using Comparator.comparingDouble()
    public List<Transaction> sortByAmount() {
        List<Transaction> sorted = new ArrayList<>(transactions);
        sorted.sort(Comparator.comparingDouble(Transaction::getAmount));
        return sorted;
    }
    @Override
    public String toString() {
        if (transactions.isEmpty()) {
            return "No transactions recorded.";
        }
        StringBuilder sb = new StringBuilder("--- Transaction History ---\n");
        for (Transaction tx : transactions) {
            sb.append(tx.toString()).append("\n");
        }
        return sb.toString();
    }
}
