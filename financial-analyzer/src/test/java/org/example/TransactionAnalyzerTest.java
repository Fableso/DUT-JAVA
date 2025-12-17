package org.example;

import org.example.model.Transaction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.example.TransactionAnalyzer.*;

class TransactionAnalyzerTest {
    @Test
    public void testCalculateTotalBalance() {
        Transaction transaction1 = new Transaction("2023-01-01", 100.0, "Дохід");
        Transaction transaction2 = new Transaction("2023-01-02", -50.0, "Витрата");
        Transaction transaction3 = new Transaction("2023-01-03", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);


        double result = calculateTotalBalance(transactions);

        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    public void testCountTransactionsByMonth() {
        Transaction transaction1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction transaction2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction transaction3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2, transaction3);


        int countFeb = countTransactionsByMonth(transactions, "02-2023");
        int countMar = countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    public void testFindTopExpenses() {
        Transaction t1 = new Transaction("01-01-2023", -100.0, "Мала витрата");
        Transaction t2 = new Transaction("02-01-2023", -1200.0, "Топ 1");
        Transaction t3 = new Transaction("03-01-2023", -1100.0, "Топ 2");
        Transaction t4 = new Transaction("04-01-2023", -1000.0, "Топ 3");
        Transaction t5 = new Transaction("05-01-2023", -900.0, "Топ 4");
        Transaction t6 = new Transaction("06-01-2023", -800.0, "Топ 5");
        Transaction t7 = new Transaction("07-01-2023", -700.0, "Топ 6");
        Transaction t8 = new Transaction("08-01-2023", -600.0, "Топ 7");
        Transaction t9 = new Transaction("09-01-2023", -500.0, "Топ 8");
        Transaction t10 = new Transaction("10-01-2023", -400.0, "Топ 9");
        Transaction t11 = new Transaction("11-01-2023", -300.0, "Топ 10");
        Transaction t12 = new Transaction("12-01-2023", -50.0, "Дуже мала витрата");
        Transaction t13 = new Transaction("13-01-2023", 500.0, "Дохід");

        List<Transaction> transactions = Arrays.asList(
                t1, t2, t3, t4, t5, t6, t7, t8, t9, t10, t11, t12, t13
        );


        List<Transaction> result = findTopExpenses(transactions);

        Assertions.assertEquals(10, result.size(), "Має повернути лише 10 записів");

        Assertions.assertEquals(-1200.0, result.get(0).getAmount(), "Першим елементом має бути найбільша витрата");

        Assertions.assertEquals(-300.0, result.get(9).getAmount(), "Останнім елементом топ-10 має бути -300");

        boolean hasIncome = false;
        for (Transaction t : result) {
            if (t.getAmount() > 0) {
                hasIncome = true;
                break;
            }
        }
        Assertions.assertFalse(hasIncome, "У списку витрат не повинно бути доходів");
    }
}
