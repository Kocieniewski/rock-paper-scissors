package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> input = List.of(
                "A Y",
                "B X",
                "C Z"
        );

        System.out.println(calculateTotalScore(input));
    }

    public static int calculateTotalScore(List<String> rounds) {
        int totalScore = 0;

        for (String round : rounds) {
            char opponent = round.charAt(0);
            char you = round.charAt(2);
            totalScore += scoreRound(opponent, you);
        }

        return totalScore;
    }

    public static int scoreRound(char opponent, char you) {
        return getShapeScore(you) + getResultScore(opponent, you);
    }

    public static int getShapeScore(char you) {
        return switch (you) {
            case 'X' -> 1;
            case 'Y' -> 2;
            case 'Z' -> 3;
            default -> 0;
        };
    }

    public static int getResultScore(char opponent, char you) {
        if ((opponent == 'A' && you == 'X') ||
                (opponent == 'B' && you == 'Y') ||
                (opponent == 'C' && you == 'Z')) {
            return 3;
        }

        if ((opponent == 'A' && you == 'Y') ||
                (opponent == 'B' && you == 'Z') ||
                (opponent == 'C' && you == 'X')) {
            return 6;
        }

        return 0;
    }
}