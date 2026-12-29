package com.banking.util;
import com.banking.transaction.Transaction;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
public class TransactionReport{
    public void generateReport(List<Transaction> transactions){
        try (FileWriter writer = new FileWriter("transactions.txt")){
            writer.write("=== BANKING TRANSACTION REPORT ===\n");
            for (Transaction tx : transactions){
                writer.write(tx.toString() + "\n");
            }
        } catch (IOException e){
            System.err.println("Error generating transaction report: " + e.getMessage());
        }
    }
}
