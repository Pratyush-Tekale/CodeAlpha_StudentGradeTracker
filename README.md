# Student Grade Tracker

A Java Swing desktop application built for **CodeAlpha Java Internship — Task 1**. It manages student subject marks, calculates per-student statistics, and displays a live class-wide summary report.

## Features
- Add and update subject-wise marks (`0–100`) per student
- Automatic calculation of **average**, **highest**, and **lowest** scores per student
- Read-only `JTable` summary view with live class-wide stats (Total Students, Class Average, Top Score, Lowest Score)
- Input validation with error dialogs for empty fields, non-numeric input, and out-of-range marks
- Clear fields and full data reset options

## Architecture & Design
- **`src/Student.java`**: Pure data and business logic layer (decoupled from UI). Uses a `HashMap<String, Double>` for subject-to-marks mapping and `Iterator` for score calculations.
- **`src/GradeTrackerGUI.java`**: Event-driven Java Swing UI using an `ArrayList<Student>` to manage student records, separated from the core model logic.

## How to Run
1. Open the project in **Eclipse** (or any Java IDE) with **JDK 17+**.
2. Right-click `src/GradeTrackerGUI.java` → **Run As** → **Java Application**.

Or compile and run from the terminal inside `src/`:
```bash
javac Student.java GradeTrackerGUI.java
java GradeTrackerGUI
