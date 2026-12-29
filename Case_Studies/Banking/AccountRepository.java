package com.banking.repository;
import com.banking.account.Account;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class AccountRepository<T extends Account> {
    private Map<String, T> accounts;
    public AccountRepository() {
        this.accounts=new HashMap<>();
    }
    public AccountRepository(Map<String, T> accounts) {
        this.accounts=new HashMap<>(accounts);
    }
    public void addAccount(T account) {
        // TODO: Store account using account number as key.
        if(account!=null){
            accounts.put(account.getAccountNumber(),account);
        }
    }
    public T findAccount(String accountNumber) {
        // TODO: Return matching account or null.
        return accounts.get(accountNumber);
    }
    public void deleteAccount(String accountNumber) {
        // TODO: Remove account.
        accounts.remove(accountNumber);
    }

    public List<T> findAll() {
        // TODO: Iterate over values and display accounts
        return new ArrayList<>(accounts.values());
    }

    @Override
    public String toString() {
        if (accounts.isEmpty()) {
            return "No accounts found in repository.";
        }
        StringBuilder sb = new StringBuilder("Registered Bank Accounts: \n");
        for (T account : accounts.values()) {
            sb.append(account.toString()).append("\n");
        }
        return sb.toString();
    }
}