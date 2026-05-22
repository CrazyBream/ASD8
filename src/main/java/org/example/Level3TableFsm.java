package org.example;

import java.util.HashMap;
import java.util.Map;

public class Level3TableFsm implements Validator {
    public enum State { START, PLUS, DIGIT, LETTER, ERROR }
    public enum InputType { PLUS_SIGN, DIGIT, UPPER_LETTER, OTHER }

    private final Map<State, Map<InputType, State>> transitionTable;

    public Level3TableFsm() {
        transitionTable = new HashMap<>();

        Map<InputType, State> startTransitions = new HashMap<>();
        startTransitions.put(InputType.PLUS_SIGN, State.PLUS);
        transitionTable.put(State.START, startTransitions);

        Map<InputType, State> plusTransitions = new HashMap<>();
        plusTransitions.put(InputType.DIGIT, State.DIGIT);
        transitionTable.put(State.PLUS, plusTransitions);

        Map<InputType, State> digitTransitions = new HashMap<>();
        digitTransitions.put(InputType.DIGIT, State.DIGIT);
        digitTransitions.put(InputType.UPPER_LETTER, State.LETTER);
        transitionTable.put(State.DIGIT, digitTransitions);

        Map<InputType, State> letterTransitions = new HashMap<>();
        letterTransitions.put(InputType.UPPER_LETTER, State.LETTER);
        transitionTable.put(State.LETTER, letterTransitions);
    }

    private InputType getInputType(char c) {
        if (c == '+') return InputType.PLUS_SIGN;
        if (Character.isDigit(c)) return InputType.DIGIT;
        if (Character.isUpperCase(c)) return InputType.UPPER_LETTER;
        return InputType.OTHER;
    }

    @Override
    public boolean validate(String input) {
        if (input == null || input.isEmpty()) return false;

        State currentState = State.START;

        for (int i = 0; i < input.length(); i++) {
            InputType inputType = getInputType(input.charAt(i));

            Map<InputType, State> stateTransitions = transitionTable.getOrDefault(currentState, new HashMap<>());
            currentState = stateTransitions.getOrDefault(inputType, State.ERROR);

            if (currentState == State.ERROR) {
                return false;
            }
        }

        return currentState == State.DIGIT || currentState == State.LETTER;
    }
}
