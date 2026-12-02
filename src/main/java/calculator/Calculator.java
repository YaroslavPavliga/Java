package calculator;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Calculator {

    private void validateNumber(double value, String paramName) throws InvalidInputException {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new InvalidInputException("Некоректне значення параметра '" + paramName + "': " + value);
        }
    }

    public double add(double a, double b) throws InvalidInputException {
        validateNumber(a, "a");
        validateNumber(b, "b");
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        validateNumber(a, "a");
        validateNumber(b, "b");
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        validateNumber(a, "a");
        validateNumber(b, "b");
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        validateNumber(a, "a");
        validateNumber(b, "b");
        if (b == 0.0) {
            throw new ArithmeticException("Ділення на нуль неможливе.");
        }
        return a / b;
    }

    public double sqrt(double value) throws InvalidInputException {
        validateNumber(value, "value");
        if (value < 0.0) {
            throw new InvalidInputException("Неможливо обчислити квадратний корінь з від'ємного числа: " + value);
        }
        return Math.sqrt(value);
    }
}