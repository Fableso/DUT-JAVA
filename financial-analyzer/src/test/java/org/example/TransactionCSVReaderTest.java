package org.example;

import org.example.model.Transaction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

import static org.example.TransactionCSVReader.readTransactions;

class TransactionCSVReaderTest {

    @Test
    public void testReadTransactions() throws IOException {
        String csvData = "01-01-2023,100.00,Дохід\n" +
                "02-01-2023,-50.00,Витрата\n" +
                "03-01-2023,150.00,Дохід";

        BufferedReader reader = new BufferedReader(new StringReader(csvData));


        List<Transaction> result = readTransactions(reader);

        Assertions.assertEquals(3, result.size(), "Кількість зчитаних транзакцій неправильна");

        Transaction firstTransaction = result.get(0);
        Assertions.assertEquals("01-01-2023", firstTransaction.getDate(), "Дата першої транзакції неправильна");
        Assertions.assertEquals(100.0, firstTransaction.getAmount(), "Сума першої транзакції неправильна");
        Assertions.assertEquals("Дохід", firstTransaction.getDescription(), "Опис першої транзакції неправильний");

        Transaction secondTransaction = result.get(1);
        Assertions.assertEquals(-50.0, secondTransaction.getAmount(), "Сума другої транзакції неправильна");
    }
}