package org.example;

public class FiniteStateMachine {
    private State currentState;

    public FiniteStateMachine() {
        this.currentState = State.S;
    }

    public State process(String input) {
        currentState = State.S;

        if (input == null) {
            return currentState;
        }

        for (char c : input.toCharArray()) {
            transition(c);
            if (currentState == State.F) {
                return currentState;
            }
        }

        return currentState;
    }

    private void transition(char c) {
        switch (currentState) {
            case S:
                if (c == 'T') {
                    currentState = State.STATE_1;
                }
                break;

            case STATE_1:
                if (c == 'E') {
                    currentState = State.STATE_2;
                } else if (c == 'T') {
                    currentState = State.STATE_1;
                } else {
                    currentState = State.S;
                }
                break;

            case STATE_2:
                if (c == 'S') {
                    currentState = State.STATE_3;
                } else if (c == 'T') {
                    currentState = State.STATE_1;
                } else {
                    currentState = State.S;
                }
                break;

            case STATE_3:
                if (c == 'T') {
                    currentState = State.F;
                } else if (c == 'E') {
                    currentState = State.STATE_2;
                } else {
                    currentState = State.S;
                }
                break;

            case F:
                break;
        }
    }

    public State getCurrentState() {
        return currentState;
    }
}

