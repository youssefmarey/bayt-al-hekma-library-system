package org.example.model;

public class DVD extends LibraryItem {

    private int durationMinutes;

    public DVD(int id, String title, int durationMinutes) {
        super(id, title, "DVD", 1.00);
        setDurationMinutes(durationMinutes);
    }

    private void setDurationMinutes(int durationMinutes) {
        if (durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        } else {
            throw new IllegalArgumentException("Duration must be greater than 0");
        }
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getExtraDetail() {
        return "Duration: " + getDurationMinutes() + " minutes";
    }
}
