package automaton;

import lombok.Data;

@Data
public class TestAutomaton {

    private AutomatonState currentState = AutomatonState.S;

    public void reset() {
        this.currentState = AutomatonState.S;
    }

    // Базова реалізація за діаграмою (для демонстрації проблемних кейсів із завдання 3*)
    public static AutomatonState naiveFinalState(String input) {
        if (input == null || input.isEmpty()) {
            return AutomatonState.S;
        }
        AutomatonState state = AutomatonState.S;
        for (char ch : input.toCharArray()) {
            state = switch (state) {
                case S -> (ch == 'T') ? AutomatonState.S1 : AutomatonState.S;
                case S1 -> (ch == 'E') ? AutomatonState.S2 : AutomatonState.S;
                case S2 -> (ch == 'S') ? AutomatonState.S3 : AutomatonState.S;
                case S3 -> (ch == 'T') ? AutomatonState.F : AutomatonState.S;
                case F -> AutomatonState.F;
            };
        }
        return state;
    }

    // Виправлена реалізація скінченного автомата для розпізнавання слова "TEST"
    public AutomatonState process(String input) {
        reset();
        if (input == null || input.isEmpty()) {
            return currentState;
        }
        for (char ch : input.toCharArray()) {
            step(ch);
        }
        return currentState;
    }

    public AutomatonState step(char ch) {
        currentState = switch (currentState) {
            case S -> switch (ch) {
                case 'T' -> AutomatonState.S1;
                default -> AutomatonState.S;
            };
            case S1 -> switch (ch) {
                case 'E' -> AutomatonState.S2;
                case 'T' -> AutomatonState.S1;
                default -> AutomatonState.S;
            };
            case S2 -> switch (ch) {
                case 'S' -> AutomatonState.S3;
                case 'T' -> AutomatonState.S1;
                default -> AutomatonState.S;
            };
            case S3 -> switch (ch) {
                case 'T' -> AutomatonState.F;
                default -> AutomatonState.S;
            };
            case F -> AutomatonState.F;
        };
        return currentState;
    }

    public static boolean containsTest(String input) {
        return new TestAutomaton().process(input) == AutomatonState.F;
    }
}