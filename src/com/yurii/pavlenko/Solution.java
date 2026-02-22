package com.yurii.pavlenko;

/**
 * Automates student grading using grouped switch expressions.
 */
public class Solution {
    public static void main(String[] args) {
        // Initial student score
        int studentScore = 9;

        // Modern switch expression with multi-value case grouping
        String finalGrade = switch (studentScore) {
            case 5, 6, 7 -> "Good";
            case 8, 9, 10 -> "Excellent";
            default -> "Needs more effort";
        };

        // Output the result
        System.out.println("Score: " + studentScore);
        System.out.println("Grade: " + finalGrade);
    }
}