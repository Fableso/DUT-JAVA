package org.example;

import org.example.model.Transaction;

import java.util.List;
import java.util.Map;

public abstract class TransactionReportGenerator {

    private static final double GRAPH_SCALE = 1000.0;

    private TransactionReportGenerator() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printExpensesByCategory(Map<String, Double> expensesByCategory) {
        System.out.println("\n--- Витрати по категоріях ---");
        for (Map.Entry<String, Double> entry : expensesByCategory.entrySet()) {
            String category = entry.getKey();
            Double amount = entry.getValue();

            printGraph(category, amount);
        }
    }

    public static void printExpensesByMonth(Map<String, Double> expensesByMonth) {
        System.out.println("\n--- Витрати по місяцях ---");
        for (Map.Entry<String, Double> entry : expensesByMonth.entrySet()) {
            String month = entry.getKey();
            Double amount = entry.getValue();

            printGraph(month, amount);
        }
    }

    private static void printGraph(String label, double amount) {
        double absAmount = Math.abs(amount);

        int starCount = (int) (absAmount / GRAPH_SCALE);

        String bar = "*".repeat(starCount);

        System.out.printf("%-20s: %10.2f %s%n", label, amount, bar);
    }
}
