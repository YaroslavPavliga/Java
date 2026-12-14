package automaton;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum AutomatonState {
    S("S"),
    S1("1"),
    S2("2"),
    S3("3"),
    F("F");

    private final String code;

    @Override
    public String toString() {
        return code;
    }
}