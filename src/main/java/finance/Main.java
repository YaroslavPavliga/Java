package finance;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "https://informer.com.ua/dut/java/pr2.csv";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);

        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        String monthYear = "01-2024";
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear);
        TransactionReportGenerator.printTransactionsCountByMonth(monthYear, transactionsCount);

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);

        TransactionReportGenerator.printMonthExpenseExtremes(
                monthYear,
                TransactionAnalyzer.findLargestExpenseByMonth(transactions, monthYear),
                TransactionAnalyzer.findSmallestExpenseByMonth(transactions, monthYear)
        );

        TransactionReportGenerator.printVisualSummary(
                "Витрати за категоріями",
                TransactionAnalyzer.calculateExpensesByCategory(transactions),
                1000.0
        );

        TransactionReportGenerator.printVisualSummary(
                "Витрати за місяцями",
                TransactionAnalyzer.calculateExpensesByMonth(transactions),
                1000.0
        );
    }
}