package org.example;

import java.util.regex.Pattern;

public class Level1RegexValidator implements Validator {
    private static final Pattern PATTERN = Pattern.compile("^\\+[0-9]+([0-9]|[A-Z])+$");

    @Override
    public boolean validate(String input) {
        if (input == null) return false;
        return PATTERN.matcher(input).matches();
    }
}
