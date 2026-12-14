package automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class   TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();

    @ParameterizedTest(name = "input=\"{0}\" -> expectedState={1}")
    @CsvSource({
            "abcTESTabc, F",
            "abcTES, 3",
            "TEST, F",
            "xxTEST, F",
            "TESTyy, F",
            "abcTE, 2",
            "abcT, 1",
            "abc, S",
            "12345, S",
            "test, S",
            "TeSt, S"
    })
    void testStandardAndPartialCases(String input, String expectedStateCode) {
        AutomatonState actual = automaton.process(input);
        Assertions.assertEquals(expectedStateCode, actual.getCode());
    }

    @ParameterizedTest(name = "empty/null input=\"{0}\" -> state S")
    @NullAndEmptySource
    void testNullAndEmptyInput(String input) {
        Assertions.assertEquals(AutomatonState.S, automaton.process(input));
    }

    @ParameterizedTest(name = "overlapping/tricky input=\"{0}\" -> state F")
    @ValueSource(strings = {
            "TTEST",
            "TTT TEST",
            "TETEST",
            "TESTEST",
            "TTTEST",
            "abTTESTcd",
            "T E S TTEST"
    })
    void testOverlappingAndTrickyStringsReachFinalState(String input) {
        AutomatonState actual = automaton.process(input);
        Assertions.assertEquals(AutomatonState.F, actual);
        Assertions.assertTrue(TestAutomaton.containsTest(input));
    }

    @Test
    void testNaiveAutomatonFailsOnDoubleLeadingT() {
        String trickyInput = "TTEST";
        Assertions.assertNotEquals(AutomatonState.F, TestAutomaton.naiveFinalState(trickyInput));
        Assertions.assertEquals(AutomatonState.F, automaton.process(trickyInput));
    }
}