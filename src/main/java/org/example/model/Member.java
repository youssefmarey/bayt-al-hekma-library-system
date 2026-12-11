package org.example.model;

public class Member {
    private int id;
    private String name;
    private String typeName;
    private int borrowLimit = 0;
    private int borrowedCount = 0;

    public Member(int id, String name, String typeName, int borrowLimit) {
        setId(id);
        setName(name);
        this.typeName = typeName;
        setBorrowLimit(borrowLimit);
    }

    private void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ID Must be positive");
        }
    }

    public int getId() {
        return id;
    }

    private void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is empty");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void setBorrowLimit(int borrowLimit) {
        if (borrowLimit <= 0) {
            throw new IllegalArgumentException("Borrow limit must be greater than 0");
        }
        this.borrowLimit = borrowLimit;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public String getTypeName() {
        return typeName;
    }

    public boolean canBorrow() {
        return getBorrowedCount() < getBorrowLimit();
    }

    public void addBorrowed() {
        borrowedCount++;
    }

    public void removeBorrowed() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    public String getExtraDetail() {
        return "";
    }

    public String getSummary() {
        return typeName + " | ID: " + id + " | Name: " + name + " | " + getExtraDetail() + " | Held: " + borrowedCount + "/" + borrowLimit;
    }

}
