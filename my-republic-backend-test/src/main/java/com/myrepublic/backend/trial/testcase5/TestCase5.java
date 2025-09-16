package com.myrepublic.backend.trial.testcase5;

public class TestCase5 {

    public String generateAlphabetTriangle(int rows) {
        StringBuilder result = new StringBuilder();
        char letter = 'A';

        for (int i = 0; i < rows; i++) {
            for (int j = rows - i; j > 1; j--) {
                result.append("  ");
            }

            for (int j = 0; j < 2 * i + 1; j++) {
                result.append(letter++).append(" ");
            }
            result.append("\n");
        }

        return result.toString();
    }

    public String generateNumberTriangle(int rows) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < rows; i++) {
            for (int j = rows - i; j > 1; j--) {
                result.append("  ");
            }

            int number = 1;
            for (int j = 0; j <= i; j++) {
                result.append(number).append("   ");
                number = number * (i - j) / (j + 1);
            }
            result.append("\n");
        }

        return result.toString();
    }
}

