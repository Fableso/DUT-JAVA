package org.example;

import org.example.model.Transaction;

import java.util.List;
import java.util.Map;

import static org.example.TransactionAnalyzer.*;
import static org.example.TransactionCSVReader.*;
import static org.example.TransactionReportGenerator.*;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = getTransactionsFromUrl(filePath);


        Double totalBalance = calculateTotalBalance(transactions);
        printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int transactionsCount = countTransactionsByMonth(transactions, monthYear);
        Map<String, Double> byCategory = getExpensesByCategory(transactions);
        Map<String, Double> byMonth = getExpensesByMonth(transactions);

        printExpensesByCategory(byCategory);
        printExpensesByMonth(byMonth);
    }

}
