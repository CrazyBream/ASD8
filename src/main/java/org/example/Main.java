package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== РІВЕНЬ 1 (Регулярні вирази) ===");
        runLevel1();

        System.out.println("\n=== РІВЕНЬ 2 (Скінченний автомат switch) ===");
        runLevel2();

        System.out.println("\n=== РІВЕНЬ 3 (Скінченний автомат таблиця) ===");
        runLevel3();
    }

    private static void runLevel1() {
        Validator validator = new Level1RegexValidator();
        try (BufferedReader reader = new BufferedReader(new FileReader("level1.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                boolean isValid = validator.validate(line);
                System.out.printf("Слово '%s': %b\n", line, isValid);
            }
        } catch (IOException e) {
            System.err.println("Помилка читання файлу level1.txt: " + e.getMessage());
        }
    }

    private static void runLevel2() {
        Validator validator = new Level2SwitchFsm();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть рядок для перевірки автоматом (switch): ");
        String input = scanner.nextLine();

        boolean isValid = validator.validate(input);
        System.out.printf("Слово '%s': %b\n", input, isValid);
    }

    private static void runLevel3() {
        Validator validator = new Level3TableFsm();
        try (BufferedReader reader = new BufferedReader(new FileReader("level3.txt"))) {
            String text;
            while ((text = reader.readLine()) != null) {
                String[] words = text.split(":");
                for (String word : words) {
                    if (word.isEmpty()) continue;
                    boolean isValid = validator.validate(word);
                    System.out.printf("Слово '%s': %b\n", word, isValid);
                }
            }
        } catch (IOException e) {
            System.err.println("Помилка читання файлу level3.txt: " + e.getMessage());
        }
    }
}