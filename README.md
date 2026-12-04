# Student Grade Manager

A Java OOP console application for managing students and their grades in Math and Science using a Student class and an array of Student objects.

## Project Structure & Requirements
- **Student Class**:
  - Fields: private final int id, private String name, private double mathGrade, and private double scienceGrade.
  - Static counter private static int studentCount with getStudentCount() incremented once per created object (including constructor chaining).
  - Two constructors (Student(int id, String name) chaining to Student(int id, String name, double mathGrade, double scienceGrade)).
  - Getters for fields and validated grade setters (0 to 100, keeping the previous value on invalid input).
  - getAverage(), getStatus() (Pass if average >= 60, otherwise Fail), and displayInfo().
- **Main Class & Menu Operations**:
  - Reads a positive number of students, validates unique student IDs, validates grades (0–100), and stores Student objects in an array (Student[]).
  - Interactive menu supporting:
    1. Display all students (with total count via Student.getStudentCount())
    2. Search student by ID
    3. Update student grades by ID (with validation)
    4. Display student with the highest average
    5. Display passed students (average >= 60)
    6. Display pass/fail totals
    0. Exit

## Concepts Used
- Classes, objects, methods, and constructors
- Access modifiers, static, and final
- Arrays, loops, and conditional statements
