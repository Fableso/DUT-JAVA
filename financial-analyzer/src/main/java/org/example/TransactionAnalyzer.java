package org.example;

import org.example.model.Transaction;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private TransactionAnalyzer() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static Double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for(Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static Integer countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for(Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(transaction.getDate(), DATE_FORMATTER);
            String transactionMonthYear = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
            if (transactionMonthYear.equals(monthYear)) {
                count++;
            }
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparing(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    public static Optional<Transaction> findMostExpensiveInPeriod(List<Transaction> transactions, LocalDate startDate, LocalDate endDate) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> isDateInPeriod(t.getDate(), startDate, endDate))
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Optional<Transaction> findLeastExpensiveInPeriod(List<Transaction> transactions, LocalDate startDate, LocalDate endDate) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> isDateInPeriod(t.getDate(), startDate, endDate))
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Map<String, Double> getExpensesByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription,
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }

    public static Map<String, Double> getExpensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        t -> {
                            LocalDate date = LocalDate.parse(t.getDate(), DATE_FORMATTER);
                            return date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
                        },
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }

    private static boolean isDateInPeriod(String dateStr, LocalDate start, LocalDate end) {
        LocalDate date = LocalDate.parse(dateStr, DATE_FORMATTER);
        return !date.isBefore(start) && !date.isAfter(end);
    }
}
