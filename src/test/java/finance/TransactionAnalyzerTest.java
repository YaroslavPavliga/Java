package finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class TransactionAnalyzerTest {

    @Test
    void testCalculateTotalBalance() {
        Transaction t1 = new Transaction("01-01-2023", 100.0, "Дохід");
        Transaction t2 = new Transaction("02-01-2023", -50.0, "Витрата");
        Transaction t3 = new Transaction("03-01-2023", 150.0, "Дохід");

        double result = TransactionAnalyzer.calculateTotalBalance(Arrays.asList(t1, t2, t3));
        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    void testCountTransactionsByMonth() {
        Transaction t1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction t2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction t3 = new Transaction("05-03-2023", 100.0, "Дохід");

        List<Transaction> transactions = Arrays.asList(t1, t2, t3);

        Assertions.assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023"));
        Assertions.assertEquals(1, TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023"));
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = List.of(
                new Transaction("01-01-2024", 5000.0, "Зарплата"),
                new Transaction("02-01-2024", -100.0, "Кава"),
                new Transaction("03-01-2024", -500.0, "Аптека"),
                new Transaction("04-01-2024", -300.0, "Сільпо")
        );

        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);
        Assertions.assertEquals(3, top.size());
        Assertions.assertEquals(-500.0, top.get(0).getAmount());
        Assertions.assertEquals(-300.0, top.get(1).getAmount());
        Assertions.assertEquals(-100.0, top.get(2).getAmount());
    }

    @Test
    void testFindLargestAndSmallestExpenseByMonth() {
        List<Transaction> transactions = List.of(
                new Transaction("05-01-2024", -1200.0, "Оренда"),
                new Transaction("10-01-2024", -150.0, "Кав'ярня"),
                new Transaction("12-01-2024", -600.0, "Бензин"),
                new Transaction("15-02-2024", -5000.0, "Інший місяць")
        );

        Optional<Transaction> largest = TransactionAnalyzer.findLargestExpenseByMonth(transactions, "01-2024");
        Optional<Transaction> smallest = TransactionAnalyzer.findSmallestExpenseByMonth(transactions, "01-2024");

        Assertions.assertTrue(largest.isPresent());
        Assertions.assertEquals(-1200.0, largest.get().getAmount());

        Assertions.assertTrue(smallest.isPresent());
        Assertions.assertEquals(-150.0, smallest.get().getAmount());
    }
}