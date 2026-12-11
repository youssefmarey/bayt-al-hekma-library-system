package org.example.model;

public class Student extends Member{
    private int grade;
    public Student(int id, String name, int grade) {
        super(id , name , "Student" , 3);
        setGrade(grade);
    }

    private void setGrade(int grade) {
        if (grade < 1 || grade > 12) {
            throw new IllegalArgumentException("Grade Must be 1 to 12");
        }
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " +getGrade();
    }
}
