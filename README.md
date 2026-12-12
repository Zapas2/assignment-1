# Assignment 1 – Student Management System

**Student:** Nurlybay Nurkhat
**Group:** BDA2605

## Project Overview

This is a simple Java console program for managing students and courses. It has three classes: `Student`, `Course` and `Main`.
The goal of the project is to practice OOP basics: classes, objects, constructors, encapsulation, getters/setters and arrays of objects.

Topics used in the project:
- data types, variables, conditions and loops
- classes, constructors and methods
- private fields with getters and setters (encapsulation)
- arrays of objects (`Student[]`)
- composition (a `Course` contains `Student` objects)

## Class Descriptions

### Student
Fields (all private): `name`, `id`, `major`, `gpa`, `credits`.

The constructor takes `name`, `id` and `major`. GPA starts at `0.0` and credits start at `0`.

Methods:
- getters and setters for all fields
- `addCredits(int c)` – adds credits (negative numbers are not allowed)
- `updateGPA(double newGPA)` – sets the GPA if it is between 0 and 4
- `isHonors()` – returns true if GPA is 3.5 or higher
- `toString()` – returns student info as text

### Course
Fields (all private): `courseName`, `instructor`, `students[]`.

The constructor takes the course name, instructor and the size of the array.

Methods:
- `addStudent(Student s, int index)` – puts a student into the array, prints an error if the index is wrong
- `courseAverageGPA()` – average GPA of all students in the course
- `highestCreditStudent()` – returns the student with the most credits
- `toString()` – course summary

Course and Student have a **composition** relationship: a course holds an array of Student objects.

### Main
Creates 5 students, changes their GPA and credits, prints them, adds them to a course and prints the course results.
It also has three static methods for array processing:
- `getTopStudent(Student[] arr)` – student with the highest GPA
- `countHonors(Student[] arr)` – number of honors students
- `totalCredits(Student[] arr)` – sum of all credits

## How to Compile and Run

```
cd src
javac *.java
java Main
```

## Screenshots

Program output:

![output](docs/screenshots/outputs.png)

## Reflection

In this assignment I practiced writing classes in Java and learned how encapsulation works in practice. Making the fields private and using getters and setters means that other classes cannot put wrong data into the object directly, for example the GPA can't be set to 5.0 because `updateGPA` checks it. I also learned how to work with an array of objects and how one class can contain objects of another class (composition).

The main challenge was handling empty places in the `students` array of the Course class, because if not all places are filled there are `null` values and the program can crash. I fixed it by checking for `null` in the loops. Overall OOP makes the code more organized and easier to change, because each class is responsible for its own data.
