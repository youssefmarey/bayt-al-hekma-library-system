package org.example.model;

public abstract class LibraryItem {
    private int id;
    private String title;
    private String typeName;
    private double dailyLateFee;
    private int borrowerId = 0;

    public LibraryItem(int id, String title, String typeName, double dailyLateFee) {
        setId(id);
        setTitle(title);
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
    }

    private void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ID Must be positive");
        }
    }

    private void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is empty");
        } else {
            this.title = title;
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (isAvailable() && memberId > 0) {
            borrowerId = memberId;
            return true;
        }
        return false;
    }

    public boolean returnBy(int memberId) {
        if (memberId == borrowerId && memberId > 0) {
            borrowerId = 0;
            return true;
        }
        return false;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        } else {
            return dailyLateFee * daysLate;
        }
    }

    public abstract String getExtraDetail();

    public String  getSummary() {
        String available = isAvailable() ? "Available" : "Borrowed by: "+borrowerId;
        return typeName +" | ID: "+id+" | Title: "+title+" | "+getExtraDetail()+" | "+available;
    }

}
