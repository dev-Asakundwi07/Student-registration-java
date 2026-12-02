# Student Registration (Java)

A Java console program built around a `Student` class. It stores a student's details and checks the input before saving it.

I built this as a first-year Computer Science (Diploma) student at Tshwane University of Technology to practise classes, objects, encapsulation and validation.

## What it does

- Stores a student number, name, age and course
- Keeps the data **private**, so other code can only change it through the class's methods (encapsulation)
- Checks the input before saving it:
  - Name cannot be empty
  - Age must be between 16 and 68
  - Course cannot be empty
- Reads the details from the user with `Scanner`
- Prints all of the student's details neatly

## Project structure

| File | Purpose |
|------|---------|
| `Student.java` | The class: private fields, constructor, getters, setters, `registerCourse()` and `displayDetails()` |
| `StudentMain.java` | The main program: asks the user for the details, creates a `Student` and displays it |

## How to run it

You need the Java Development Kit (JDK) installed.

```
javac Student.java StudentMain.java
java StudentMain
```

## Example output

```
Enter student number: 260000001
Enter name: Thabo
Enter age: 19
Enter course: Diploma in Computer Science
Thabo registered for Diploma in Computer Science

---- Student Details -----
Student Number: 260000001
Name: Thabo
Age: 19
Course: Diploma in Computer Science
---------------------------------
```

Example with an invalid age:

```
Enter age: 5
Invalid age. Must be between 16 and 68.
```

## What I learned

- Writing a class with private data members and a constructor
- Using getters and setters
- Validating input with `if` statements
- Using `this` to tell fields and parameters apart
- Using `trim()` and `isEmpty()` on strings
- Reading keyboard input with `Scanner`, and why `nextLine()` is needed after `nextInt()`
- Compiling and running Java programs from the command line

## Ideas for improvement

- Keep asking the user until they enter a valid age, instead of creating a student with age 0
- Throw an exception for invalid input instead of printing a message
- Add a `StudentManager` class that stores many students in an `ArrayList`
- Add a menu to add, search, update and delete students
- Save students to a text file so they are not lost when the program closes
