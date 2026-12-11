package org.example;


import org.example.model.*;

import java.util.Scanner;

public class Main {
    private static final Scanner scan = new Scanner(System.in);

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String readStr = scan.nextLine();
            try {
                int id = Integer.parseInt(readStr.trim());
                return id;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please try again");
            }
        }

    }

    public static String readString(String message) {
        while (true) {
            System.out.print(message);
            String readStr = scan.nextLine();
            if (readStr.isBlank()) {
                System.out.println("Input cannot be empty, please try again");
            } else {
                return readStr.trim();
            }
        }
    }

    public static void printMenu() {
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    public static void borrowItem(Library library) {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully");
        }

    }

    public static void returnItem(Library library) {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        int daysLate = readInt("Enter days late: ");
        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.println(String.format("Item returned successfully. Late fee: EGP %.2f", fee));
        }
    }

    public static void addItem(Library library) {
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int option = readInt("Choose Option: ");
        if (option > 3 || option < 1) {
            System.out.println("Option must be 1 to 3");
            return;
        }
        String title = readString("Enter Title: ");
        int id = readInt("Enter ID: ");
        if (id <= 0) {
            System.out.println("ID Must be greater than 0");
            return;
        }

        switch (option) {
            case 1:
                Book book = new Book(id, title, readString("Enter Author: "));
                if (library.addItem(book)) {
                    System.out.println("Book added Successfully, ID: " + book.getId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor());
                }
                break;
            case 2:
                int issueNumber = readInt("Enter Issue: ");
                if (issueNumber <= 0) {
                    System.out.println("Issue number must be greater than 0");
                    return;
                }
                Magazine magazine = new Magazine(id, title, issueNumber);
                if (library.addItem(magazine)) {
                    System.out.println("Magazine added Successfully, ID: " + magazine.getId() + ", Title: " + magazine.getTitle() + ", issueNumber: " + magazine.getIssueNumber());
                }
                break;
            case 3:
                int durationMinutes = readInt("Enter Duration: ");
                if (durationMinutes <= 0) {
                    System.out.println("Duration Minutes must be greater than 0");
                    return;
                }
                DVD dvd = new DVD(id, title, durationMinutes);
                if (library.addItem(dvd)) {
                    System.out.println("DVD added Successfully, ID: " + dvd.getId() + ", Title: " + dvd.getTitle() + ", durationMinutes: " + dvd.getDurationMinutes());
                }
                break;
        }
    }

    public static void registerMember(Library library) {
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int option = readInt("Choose Option: ");
        if (option > 2 || option < 1) {
            System.out.println("Option must be 1 to 2");
            return;
        }
        String name = readString("Enter Name: ");
        int id = readInt("Enter ID: ");
        if (id <= 0) {
            System.out.println("ID Must be greater than 0");
            return;
        }

        switch (option) {
            case 1:
                int grade = readInt("Enter Grade: ");
                if (grade > 12 || grade < 1) {
                    System.out.println("grade Must be 1 to 12");
                    return;
                }
                Student student = new Student(id, name, grade);
                if (library.registerMember(student)) {
                    System.out.println("Student added Successfully, ID: " + student.getId() + ", Name: " + student.getName() + ", Grade: " + student.getGrade());
                }
                break;
            case 2:
                String department = readString("Enter Department: ");
                Teacher teacher = new Teacher(id, name, department);
                if (library.registerMember(teacher)) {
                    System.out.println("Teacher added Successfully, ID: " + teacher.getId() + ", Name: " + teacher.getName() + ", Department: " + teacher.getDepartment());
                }
                break;
        }

    }

    public static void main(String[] args) {
        Library library = new Library();
        int option;
        do {
            printMenu();
            option = readInt("Choose Option: ");
            switch (option) {
                case 1:
                    addItem(library);
                    break;
                case 2:
                    registerMember(library);
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowItem(library);
                    break;
                case 6:
                    returnItem(library);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid Option");
            }

        } while (option != 0);
    }
}
