package org.example;

public class Level2SwitchFsm implements Validator {
    @Override
    public boolean validate(String input) {
        if (input == null || input.isEmpty()) return false;

        int state = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            switch (state) {
                case 0:
                    if (c == '+') state = 1;
                    else return false;
                    break;
                case 1:
                    if (Character.isDigit(c)) state = 2;
                    else return false;
                    break;
                case 2:
                    if (Character.isDigit(c)) state = 2;
                    else if (Character.isUpperCase(c)) state = 3;
                    else return false;
                    break;
                case 3:
                    if (Character.isUpperCase(c)) state = 3;
                    else return false;
                    break;
                default:
                    return false;
            }
        }
        return state == 2 || state == 3;
    }
}
