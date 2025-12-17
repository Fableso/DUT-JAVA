package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Finite State Machine Tests")
class FiniteStateMachineTest {

    private FiniteStateMachine fsm;

    @BeforeEach
    void setUp() {
        fsm = new FiniteStateMachine();
    }

    @ParameterizedTest(name = "Input \"{0}\" should reach state F")
    @MethodSource("provideTestFoundCases")
    @DisplayName("Test cases where TEST is found")
    void testTESTFound(String input, String description) {
        State result = fsm.process(input);
        assertEquals(State.F, result,
            String.format("Input '%s' (%s) should reach final state F", input, description));
    }

    static Stream<Arguments> provideTestFoundCases() {
        return Stream.of(
            Arguments.of("TEST", "exact match"),
            Arguments.of("abcTESTabc", "TEST in the middle"),
            Arguments.of("TESTabc", "TEST at the beginning"),
            Arguments.of("abcTEST", "TEST at the end"),
            Arguments.of("TESTEST", "TEST followed by EST"),
            Arguments.of("TTTEST", "multiple T's before EST"),
            Arguments.of("TESTING", "TEST with extra characters"),
            Arguments.of("aTESTb", "TEST between single characters"),
            Arguments.of("TEST TEST", "multiple TEST occurrences"),
            Arguments.of("xyzTESTxyz", "TEST with prefix and suffix"),
            Arguments.of("TESTTEST", "consecutive TEST"),
            Arguments.of("123TEST456", "TEST with numbers"),
            Arguments.of("TESESTEST", "TES-E-S-TEST overlapping pattern"),
            Arguments.of("TESESESTEST", "multiple TES-E patterns before TEST"),
            Arguments.of("TESESEST", "TES-E-S-E-ST should find TEST"),
            Arguments.of("aTESESESTb", "overlapping pattern in middle")
        );
    }

    @ParameterizedTest(name = "Input \"{0}\" should reach state {1}")
    @CsvSource({
        "'', S",
        "abc, S",
        "xyz, S",
        "123, S",
        "T, STATE_1",
        "TT, STATE_1",
        "TE, STATE_2",
        "TETE, STATE_2",
        "TES, STATE_3",
        "abcTES, STATE_3",
        "TESA, S",
        "TESS, S",
        "TXST, STATE_1",
        "EST, STATE_1",
        "TST, STATE_1",
        "TET, STATE_1",
        "ITIT, STATE_1"
    })
    @DisplayName("Test cases where TEST is not found")
    void testTESTNotFound(String input, State expectedState) {
        State result = fsm.process(input);
        assertEquals(expectedState, result,
            String.format("Input '%s' should reach state %s", input, expectedState));
    }

    @Test
    @DisplayName("Null input should return initial state S")
    void testNullInput() {
        State result = fsm.process(null);
        assertEquals(State.S, result, "Null input should return state S");
    }

    @Test
    @DisplayName("FSM should be reusable for multiple inputs")
    void testFSMReusability() {
        State result1 = fsm.process("TEST");
        assertEquals(State.F, result1, "First processing should find TEST");

        State result2 = fsm.process("abc");
        assertEquals(State.S, result2, "Second processing should reset and not find TEST");

        State result3 = fsm.process("TEST");
        assertEquals(State.F, result3, "Third processing should find TEST again");
    }

    @ParameterizedTest(name = "Input with special characters: \"{0}\"")
    @CsvSource({
        "'T E S T', STATE_1",
        "'T\nE\nS\nT', STATE_1",
        "'TEST!', F",
        "'@TEST', F",
        "'TE\tST', STATE_1",
    })
    @DisplayName("Test cases with special characters")
    void testSpecialCharacters(String input, State expectedState) {
        State result = fsm.process(input);
        assertEquals(expectedState, result);
    }

    @ParameterizedTest(name = "Case sensitive test: \"{0}\"")
    @CsvSource({
        "test, S",
        "Test, S",
        "TeST, STATE_1",
        "tEST, STATE_1",
        "TEST, F",
    })
    @DisplayName("FSM should be case-sensitive")
    void testCaseSensitivity(String input, State expectedState) {
        State result = fsm.process(input);
        assertEquals(expectedState, result, "FSM should be case-sensitive");
    }

    @Test
    @DisplayName("Test state progression T -> TE -> TES -> TEST")
    void testStateProgression() {
        assertEquals(State.STATE_1, fsm.process("T"), "Single T should reach STATE_1");
        assertEquals(State.STATE_2, fsm.process("TE"), "TE should reach STATE_2");
        assertEquals(State.STATE_3, fsm.process("TES"), "TES should reach STATE_3");
        assertEquals(State.F, fsm.process("TEST"), "TEST should reach F");
    }

    @ParameterizedTest(name = "Once F is reached with \"{0}\", it should stay in F")
    @CsvSource({
        "TESTabc",
        "TEST123",
        "TESTxyz",
        "TEST   ",
        "TEST\n\t"
    })
    @DisplayName("State F should be persistent after TEST is found")
    void testFinalStatePersistence(String input) {
        State result = fsm.process(input);
        assertEquals(State.F, result,
            "After finding TEST, FSM should remain in state F regardless of subsequent characters");
    }

    @Test
    @DisplayName("Test with long string containing TEST")
    void testLongString() {
        String longString = "a".repeat(1000) + "TEST" + "b".repeat(1000);
        State result = fsm.process(longString);
        assertEquals(State.F, result, "Should find TEST in very long string");
    }

    @ParameterizedTest(name = "Repeated partial matches: \"{0}\"")
    @CsvSource({
        "TTTTTEST, F",
        "TETETETEST, F",
        "TESTESTEST, F",
        "TTTTTTTT, STATE_1",
        "TETETETE, STATE_2",
        "TESTESTES, F"
    })
    @DisplayName("Test repeated partial matches")
    void testRepeatedPartialMatches(String input, State expectedState) {
        State result = fsm.process(input);
        assertEquals(expectedState, result);
    }

    @ParameterizedTest(name = "Overlapping pattern: \"{0}\" should find TEST")
    @CsvSource({
        "TESESTEST",
        "TESESESTEST",
        "TESESEST",
        "TESESE",
        "TESESES",
    })
    @DisplayName("Test overlapping patterns with TES-E-S sequences")
    void testOverlappingPatterns(String input) {
        State result = fsm.process(input);
        if (input.endsWith("EST")) {
            assertEquals(State.F, result,
                String.format("Input '%s' contains TEST pattern and should reach F", input));
        } else if (input.endsWith("ES")) {
            assertEquals(State.STATE_3, result,
                String.format("Input '%s' should end in STATE_3", input));
        } else if (input.endsWith("SE")) {
            assertEquals(State.STATE_2, result,
                String.format("Input '%s' should end in STATE_2", input));
        }
    }
}

