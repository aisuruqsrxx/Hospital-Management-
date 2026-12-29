# Hospital Management System

## Project Description

Hospital Management System is a Java console application created
for Assignment 2 of the Object-Oriented Programming course.

The program contains 3 patients, 3 doctors, 2 departments and
3 appointments. It allows users to manage hospital information
through a simple console menu.

## Main Features

- Display patients, doctors, departments and appointments.
- Search for a person by ID.
- Add charges and pay patient bills.
- Update a doctor's specialization.
- Handle invalid input and payment amounts.

## OOP Concepts

The project demonstrates encapsulation, inheritance,
polymorphism and abstraction through the Billable interface.

It also includes three types of object relationships:
- Aggregation between Department and Doctor.
- Association between Appointment, Patient and Doctor.
- Composition between Appointment and AppointmentDetails.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Select Java JDK 17 or newer.
3. Open Main.java in the src folder.
4. Click Run to start the program.
5. Choose an option from the console menu or enter 0 to exit.

The project can also be run through the terminal:

```bash
javac -d out src/*.java
java -cp out Main
```

## UML Diagram

The UML class diagram can be found in the docs folder.
It represents the classes, their fields, methods and relationships.
