package finance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter MONTH_YEAR_FORMATTER = DateTimeFormatter.ofPattern("MM-yyyy");

    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0.0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        int count = 0;
        for (Transaction transaction : transactions) {
            LocalDate date = LocalDate.parse(transaction.getDate(), DATE_FORMATTER);
            String transactionMonthYear = date.format(MONTH_YEAR_FORMATTER);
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

    private static List<Transaction> filterExpensesByMonth(List<Transaction> transactions, String monthYear) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> LocalDate.parse(t.getDate(), DATE_FORMATTER)
                        .format(MONTH_YEAR_FORMATTER)
                        .equals(monthYear))
                .toList();
    }

    // Найбільша витрата за місяць (найменше від'ємне число, наприклад -9100.0)
    public static Optional<Transaction> findLargestExpenseByMonth(List<Transaction> transactions, String monthYear) {
        return filterExpensesByMonth(transactions, monthYear).stream()
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    // Найменша витрата за місяць (найближче до 0 від'ємне число, наприклад -120.0)
    public static Optional<Transaction> findSmallestExpenseByMonth(List<Transaction> transactions, String monthYear) {
        return filterExpensesByMonth(transactions, monthYear).stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    // Сумарні витрати за категоріями (додатні значення витрат для зручності звіту)
    public static Map<String, Double> calculateExpensesByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription,
                        Collectors.summingDouble(t -> Math.abs(t.getAmount()))
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    // Сумарні витрати за місяцями у форматі MM-yyyy
    public static Map<String, Double> calculateExpensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        t -> LocalDate.parse(t.getDate(), DATE_FORMATTER).format(MONTH_YEAR_FORMATTER),
                        Collectors.summingDouble(t -> Math.abs(t.getAmount()))
                ));
    }
}