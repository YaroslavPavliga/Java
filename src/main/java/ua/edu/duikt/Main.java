package automaton;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();
        List<String> samples = List.of(
                "abcTESTabc",
                "abcTES",
                "TTEST",
                "TESTEST",
                "abcTE",
                "abcT",
                ""
        );

        for (String sample : samples) {
            AutomatonState fixedState = automaton.process(sample);
            AutomatonState naiveState = TestAutomaton.naiveFinalState(sample);
            System.out.printf("Рядок: %-12s | Виправлений стан: %-2s | Наївний стан: %-2s%n",
                    "\"" + sample + "\"", fixedState, naiveState);
        }
    }
}