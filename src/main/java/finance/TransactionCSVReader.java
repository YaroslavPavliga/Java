package finance;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {

    public static List<Transaction> readTransactions(String filePath) {
        if (filePath.startsWith("http://") || filePath.startsWith("https://")) {
            return readFromUrl(filePath);
        }
        return readFromFile(Path.of(filePath));
    }

    public static List<Transaction> readFromUrl(String url) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(URI.create(url).toURL().openStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return parseLines(lines);
    }

    public static List<Transaction> readFromFile(Path path) {
        List<String> lines = new ArrayList<>();
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return parseLines(lines);
    }

    public static List<Transaction> parseLines(List<String> lines) {
        List<Transaction> transactions = new ArrayList<>();
        if (lines == null) {
            return transactions;
        }
        for (String line : lines) {
            if (line == null || line.isBlank()) {
                continue;
            }
            String[] values = line.split(",");
            if (values.length < 3) {
                continue;
            }
            String date = values[0].trim();
            double amount = Double.parseDouble(values[1].trim());
            String description = values[2].trim();
            transactions.add(new Transaction(date, amount, description));
        }
        return transactions;
    }
}