package calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Калькулятор ===");
        System.out.println("Доступні операції: +, -, *, /, sqrt");

        System.out.print("Введіть операцію: ");
        String operation = scanner.nextLine().trim();

        try {
            if ("sqrt".equalsIgnoreCase(operation)) {
                System.out.print("Введіть число: ");
                String input = scanner.nextLine().trim().replace(',', '.');
                double number = Double.parseDouble(input);

                double result = calculator.sqrt(number);
                System.out.println("Результат: " + result);
            } else {
                System.out.print("Введіть перше число: ");
                String firstInput = scanner.nextLine().trim().replace(',', '.');
                double firstNumber = Double.parseDouble(firstInput);

                System.out.print("Введіть друге число: ");
                String secondInput = scanner.nextLine().trim().replace(',', '.');
                double secondNumber = Double.parseDouble(secondInput);

                double result = switch (operation) {
                    case "+" -> calculator.add(firstNumber, secondNumber);
                    case "-" -> calculator.subtract(firstNumber, secondNumber);
                    case "*" -> calculator.multiply(firstNumber, secondNumber);
                    case "/" -> calculator.divide(firstNumber, secondNumber);
                    default -> throw new InvalidInputException("Невідома операція: '" + operation + "'.");
                };

                System.out.println("Результат: " + result);
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу: введіть коректне числове значення.");
        } catch (ArithmeticException e) {
            System.out.println("Арифметична помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка вхідних даних: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено.");
            scanner.close();
        }
    }
}