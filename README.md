NeoZone Gym Management System

A Java-based desktop application developed as a group project for CSE 215L at North South University.

Overview

The NeoZone Gym Management System is designed to simplify everyday gym operations by providing a centralized application for managing members, memberships, payments and trainer assignments.

The system is operated through a receptionist-facing graphical user interface and aims to reduce manual paperwork while keeping gym records organized.

Features

- **Member Registration:** Register new members, collect personal information and assign membership plans.
- **Membership Management:** Manage monthly, quarterly and yearly plans, including renewals.
- **Payment Processing:** Process Cash, Card and bKash payments with payment validation.
- **Discount System:** Apply student discounts and loyalty discounts.
- **Trainer Assignment:** Assign trainers based on specialization and available time slots.
- **Trainer Availability:** View trainer specializations, assigned members and available schedules.
- **Member Records:** View registered members and their membership information.
- **Payment Records:** Track payment history and calculate total collections.

## Technologies & Concepts

**Language:** Java

**GUI:** Java Swing

**Core Concepts:**
- Object-Oriented Programming
- Abstraction and Encapsulation
- Inheritance and Polymorphism
- Interfaces and Method Overriding
- Method Overloading
- Static and Final Members
- Exception Handling
- File Handling and Data Persistence
- ArrayList and LocalDate

Application Architecture

The project follows an object-oriented structure with the following main classes:

- `Person` – Abstract base class for individuals.
- `Employee` – Abstract employee class extending Person.
- `Member` – Represents gym members.
- `Trainer` – Manages trainer information and availability.
- `Receptionist` – Handles gym operations and payments.
- `Membership` – Manages membership details, pricing and renewals.
- `MembershipPlan` – Defines available membership plans.
- `Payment` – Stores payment information.
- `Payable` – Interface for payment processing.

Additional classes support the graphical interface, application initialization, data management and exception handling.

My Contributions

As the project group leader, my contributions included:

- Developing the Person, Member, Employee and Trainer and MAIN classes.
- Working on the graphical user interface.
- Implementing file handling and exception handling.
- Implementing trainer assignment and availability management.
- Implementing total payment calculation.

## Purpose

This project provided practical experience in applying Object-Oriented Programming principles to a real-world management scenario through a functional Java desktop application.
