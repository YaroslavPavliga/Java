package finance;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class TransactionCSVReaderTest {

    @Test
    void testParseLines() {
        List<String> lines = List.of(
                "05-12-2023, -450, Сільпо",
                "10-12-2023, 8000, Зарплата"
        );

        List<Transaction> result = TransactionCSVReader.parseLines(lines);

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("05-12-2023", result.get(0).getDate());
        Assertions.assertEquals(-450.0, result.get(0).getAmount());
        Assertions.assertEquals("Сільпо", result.get(0).getDescription());
        Assertions.assertEquals("10-12-2023", result.get(1).getDate());
        Assertions.assertEquals(8000.0, result.get(1).getAmount());
        Assertions.assertEquals("Зарплата", result.get(1).getDescription());
    }

    @Test
    void testReadFromFile(@TempDir Path tempDir) throws Exception {
        Path csvFile = tempDir.resolve("transactions.csv");
        Files.writeString(csvFile, """
                07-12-2023, -120, Аптека
                26-12-2023, 3000, Премія
                """);

        List<Transaction> result = TransactionCSVReader.readFromFile(csvFile);

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("07-12-2023", result.get(0).getDate());
        Assertions.assertEquals(-120.0, result.get(0).getAmount());
        Assertions.assertEquals("Аптека", result.get(0).getDescription());
        Assertions.assertEquals("26-12-2023", result.get(1).getDate());
        Assertions.assertEquals(3000.0, result.get(1).getAmount());
        Assertions.assertEquals("Премія", result.get(1).getDescription());
    }
}