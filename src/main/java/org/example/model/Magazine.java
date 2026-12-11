package org.example.model;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title, "Magazine", 0.25);
        setIssueNumber(issueNumber);
    }

    private void setIssueNumber(int issueNumber) {
        if (issueNumber > 0) {
            this.issueNumber = issueNumber;
        } else {
            throw new IllegalArgumentException("Issue number must be greater than 0");
        }
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + getIssueNumber();
    }
}
