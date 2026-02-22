# Student Grading System (JavaBasics_Task_163_V0.1)

## 📖 Description
This project showcases the advanced capabilities of **Switch Expressions** introduced in Java 14. Specifically, it demonstrates how to group multiple constants within a single `case` label using a comma-separated list. This approach significantly simplifies the logic when several inputs should result in the same output.

## 📋 Requirements Compliance
- **Task**: Map numeric scores to text grades.
- **Logic**:
    - 5, 6, 7 -> "Good"
    - 8, 9, 10 -> "Excellent"
    - Default -> "Needs more effort"
- **Mechanism**: Multi-value `case` labels with arrow (`->`) syntax.

## 🚀 Architectural Stack
- Java 14+

## 🏗️ Implementation Details
The use of multi-value `case` labels (`case 5, 6, 7 ->`) replaces the old "fall-through" pattern where multiple `case` statements had to be stacked vertically. This modern syntax is more intuitive and reduces the line count while maintaining high readability.

## 📋 Expected result
```text
Score: 9
Grade: Excellent
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        int studentScore = 9;

        String finalGrade = switch (studentScore) {
            case 5, 6, 7 -> "Good";
            case 8, 9, 10 -> "Excellent";
            default -> "Needs more effort";
        };

        System.out.println("Score: " + studentScore);
        System.out.println("Grade: " + finalGrade);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
