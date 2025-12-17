package org.example;

public class Main {
    public static void main(String[] args) {
        FiniteStateMachine fsm = new FiniteStateMachine();

        String[] testInputs = {
            "abcTESTabc",
            "abcTES",
            "TEST",
            "TESTEST",
            "TTTEST",
            "abc",
            "",
            "TESTING"
        };

        System.out.println("Finite State Machine - TEST Recognition");
        System.out.println("========================================");

        for (String input : testInputs) {
            State result = fsm.process(input);
            System.out.println("Input: \"" + input + "\" -> " + result);
        }
    }
}
