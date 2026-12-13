# Assignment 1: Object-Oriented Student Management System

A small Java project where I model students and a course using classes, objects, and arrays.

## A. Project Overview
The program keeps track of students (name, ID, major, GPA, credits) and puts them into a course. There are three files in the `src/` directory:
- `Student.java` — represents one student and the actions we can perform with their record
- `Course.java` — represents a course that holds an array of students
- `Main.java` — the driver program that instantiates objects, prints results, and runs calculations on an array of students

The main goal was to practice the core Java and OOP concepts covered in class: variables and data types, `if/else` conditions, loops, arrays, classes and constructors, encapsulation with private fields, getters/setters with validation, and class composition. The program creates five students, updates their GPA and credits, enrolls them into a course, and then identifies the top student, counts honors students, and calculates total earned credits.

## B. Class Descriptions

### Student
**Fields (all private):** `name`, `id`, `major`, `gpa`, `credits`.  
The constructor takes `name`, `id`, and `major`, initializing `gpa` to `0.0` and `credits` to `0`.

**Methods:**
- Getters and setters for every field. The setters validate incoming values (for example, GPA must be between `0.0` and `4.0` and credits cannot be negative), preventing invalid states.
- `addCredits(int c)` — adds earned credits (`c` must be positive).
- `updateGPA(double newGPA)` — updates the student's GPA.
- `isHonors()` — returns `true` if `gpa` is `3.5` or higher.
- `toString()` — returns the student's information as a readable string.

### Course
**Fields (private):** `courseName`, `instructor`, `students[]`.  
The constructor takes the course name, the instructor's name, and the capacity (size) of the student array.

**Methods:**
- `addStudent(Student s, int index)` — inserts a student into the array at the given index after checking that the student is not `null` and the index is within array bounds.
- `courseAverageGPA()` — iterates through the array and computes the average GPA (safely skipping `null` slots).
- `highestCreditStudent()` — finds and returns the student with the highest number of earned credits.
- `toString()` — returns a concise summary of the course, enrollment count, and average GPA.

**Composition Relationship:**  
`Course` contains an array of `Student` objects (`Student[]`), representing a "has-a" composition relationship. Each student exists as an independent object, while the course maintains references to enrolled students.

### Main
In addition to demonstrating `Student` and `Course` functionality, `Main` implements three static methods for processing an array of students:
- `getTopStudent(Student[] arr)` — returns the student with the highest GPA.
- `countHonors(Student[] arr)` — returns the number of students with `GPA >= 3.5`.
- `totalCredits(Student[] arr)` — returns the sum of credits earned by all students in the array.

## C. How to Compile and Run
Open a terminal in the root project folder and run:

```bash
cd src
javac *.java
java Main
```
## D. Screenshots
Program output:

![Program Output](docs/screenshots/output.png)

## E. Reflection
While doing this assignment, I understood much better why fields are made private. At first, writing getters and setters felt like extra work, but I soon saw that setters let me validate data in a single place so a student cannot receive an invalid GPA like 5.0 or negative credits. I also practiced working with arrays of objects and learned that partially filled arrays contain null elements, meaning loops must check for null before calling any methods to avoid a NullPointerException.

The most challenging parts for me were handling edge cases in addStudent and keeping the logic cleanly organized across three separate files. I also ran into minor issues like typos in identifiers and file naming mismatches that initially prevented compilation, which taught me to read compiler error messages more carefully. Overall, splitting the program into distinct classes made the code much easier to read, debug, and maintain because each class is responsible for its own state and behavior.