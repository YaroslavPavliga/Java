import calculator.Calculator;
import calculator.Main;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testBasicOperations() throws InvalidInputException {
        assertEquals(8.0, calculator.add(5.0, 3.0), 1e-9);
        assertEquals(2.0, calculator.subtract(5.0, 3.0), 1e-9);
        assertEquals(15.0, calculator.multiply(5.0, 3.0), 1e-9);
        assertEquals(2.5, calculator.divide(5.0, 2.0), 1e-9);
        assertEquals(4.0, calculator.sqrt(16.0), 1e-9);
    }

    @Test
    void testDivideByZeroThrowsArithmeticException() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10.0, 0.0));
    }

    @Test
    void testNegativeSqrtThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> calculator.sqrt(-9.0));
    }

    @Test
    void testInvalidDoubleParameterThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1.0));
        assertThrows(InvalidInputException.class, () -> calculator.multiply(1.0, Double.POSITIVE_INFINITY));
    }

    @Test
    void testMainWithInvalidStringInput() {
        String simulatedInput = "/\nabc\n5\n";
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));

            Main.main(new String[]{});
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String output = outContent.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Помилка вводу"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }

    @Test
    void testMainWithDivisionByZero() {
        String simulatedInput = "/\n10\n0\n";
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(simulatedInput.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));

            Main.main(new String[]{});
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String output = outContent.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Арифметична помилка"));
        assertTrue(output.contains("Обробку запиту завершено."));
    }
}