# Bayt Al Hekma Library Management System

A Java console application for a small community library. Staff can add books, magazines and DVDs,
register students and teachers, borrow and return items, and see the late fee when an item comes back.
It is an OOP assignment: everything runs in memory, with arrays for storage.

## Requirements
- Java 17 or later
- No external libraries

## How to run

From the project root:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out org.example.Main
```

Or open the project in IntelliJ IDEA and run `Main`.

## Menu

| Option | Action |
|--------|--------|
| 1 | Add item (Book, Magazine or DVD) |
| 2 | Register member (Student or Teacher) |
| 3 | Display items |
| 4 | Display members |
| 5 | Borrow item |
| 6 | Return item (shows the late fee) |
| 0 | Exit |

## Rules

| Item | Extra field | Late fee per day |
|------|-------------|------------------|
| Book | Author | EGP 0.50 |
| Magazine | Issue number (> 0) | EGP 0.25 |
| DVD | Duration in minutes (> 0) | EGP 1.00 |

| Member | Extra field | Max items |
|--------|-------------|-----------|
| Student | Grade (1 to 12) | 3 |
| Teacher | Department | 5 |

- Catalogue and member IDs must be positive and unique. Each array holds up to 10 objects.
- An item can be held by one member at a time. It stores the borrower's membership ID (0 means available).
- If an action fails, a reason is printed and no record changes.

## Class structure

```
org.example
 ├── Main          console menu, input checks, success messages
 ├── Library       item and member arrays, add/find/borrow/return/display rules
 └── model
      ├── LibraryItem (abstract)   ├── Book, Magazine, DVD
      └── Member                   └── Student, Teacher
```

- **LibraryItem / Member**: parent classes holding common data, with private fields and read-only getters.
  The children supply their own type name, extra detail and (for items) daily fee or (for members) borrowing limit.
- **Library**: the borrowing and returning rules are enforced here. It keeps each item's borrower ID
  and each member's held count in agreement.
- **Main**: validates input before creating objects (letters instead of numbers, blank text,
  grade outside 1 to 12, unknown menu options) so the program does not crash.

## Tests
See [TESTS.md](TESTS.md) for the ten manual test cases and their results.
