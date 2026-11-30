# Student Registration (Java)

A Java program built around a `Student` class. It stores a student's details and checks the input before saving it.

I built this as a first-year Computer Science (Diploma) student at Tshwane University of Technology to practise classes, objects, encapsulation and validation.

## What it does

- Stores a student number, name, age and course
- Keeps the data **private**, so other code can only change it through the class's methods (encapsulation)
- Checks the input before saving it:
  - Name cannot be empty
  - Age must be between 16 and 68
  - Course cannot be empty
- Prints all of the student's details neatly

## Project structure

| File | Purpose |
|---|---|
| `Student.java` | The class: private fields, constructor, getters, setters and `displayDetails()` |
| `StudentMain.java` | The main program that creates students and tests them (coming soon) |

## How to run it

You need the Java Development Kit (JDK) installed.

```
javac Student.java
```

Once the main file is added:

```
javac Student.java StudentMain.java
java StudentMain
```

## Example output

```
Thabo registered for Diploma in Computer Science
---- Student Details -----
Student Number: 12345678
Name: Thabo
Age: 19
Course: Diploma in Computer Science
---------------------------------
```

## What I learned

- Writing a class with private data members and a constructor
- Using getters and setters
- Validating input with `if` statements
- Using `this` to tell fields and parameters apart
- Using `trim()` and `isEmpty()` on strings

## Ideas for improvement

- Throw an exception for invalid input instead of printing a message
- Add a menu so a user can register students from the keyboard

## Author

Asakundwi Mpete, Computer Science student at TUT
