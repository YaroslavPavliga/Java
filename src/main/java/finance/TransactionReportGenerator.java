package finance;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {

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

    public static void printMonthExpenseExtremes(String monthYear,
                                                 Optional<Transaction> largestExpense,
                                                 Optional<Transaction> smallestExpense) {
        System.out.println("Екстремуми витрат за період " + monthYear + ":");
        System.out.println("  Найбільша витрата: " + largestExpense
                .map(t -> t.getDescription() + " (" + t.getAmount() + ")")
                .orElse("немає витрат"));
        System.out.println("  Найменша витрата: " + smallestExpense
                .map(t -> t.getDescription() + " (" + t.getAmount() + ")")
                .orElse("немає витрат"));
    }

    public static void printVisualSummary(String title, Map<String, Double> totals, double scaleUnit) {
        System.out.println(title + " (1 '*' = " + scaleUnit + "):");
        totals.forEach((key, value) -> {
            int stars = value > 0 ? Math.max(1, (int) Math.round(value / scaleUnit)) : 0;
            String bar = "*".repeat(stars);
            System.out.printf("  %-22s | %8.2f | %s%n", key, value, bar);
        });
    }
}